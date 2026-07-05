package com.smartpark.parkingsession;

import com.smartpark.DTO.ParkingSessionDTO;
import com.smartpark.exception.ResourceNotFoundException;
import com.smartpark.exception.ValidationException;
import com.smartpark.parkinglot.ParkingLotEntity;
import com.smartpark.parkinglot.ParkingLotService;
import com.smartpark.vehicle.VehicleEntity;
import com.smartpark.vehicle.VehicleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.smartpark.parkinglot.ParkingLotService.isParkingLotFull;

@Service
@RequiredArgsConstructor
public class ParkingSessionService {

    private final ParkingSessionJpaRepository parkingSessionJpaRepository;
    private final VehicleService vehicleService;
    private final ParkingLotService parkingLotService;
    private final ParkingSessionMapper parkingSessionMapper;

    @Transactional
    public ParkingSessionDTO parkVechicle(String licensePlate, BigInteger parkingLotId){
        VehicleEntity vehicle = vehicleService.getByLicensePlate(licensePlate);
        ParkingLotEntity parkingLot = parkingLotService.getByParkingLotId(parkingLotId);

        if(isVehicleParked(vehicle)){
            throw new ValidationException("Vehicle " + vehicle.getLicensePlate() + " has an active parking session.");
        }

        if(isParkingLotFull(parkingLot)){
            throw new ValidationException("Parking lot " + parkingLot.getLocation() + " is full.");
        }

        ParkingSessionEntity newParkingSession = generateParkingSessionEntity(vehicle, parkingLot);
        parkingLotService.udpateOccupiedSpace(true, parkingLot);

        return mapParkingSessionDTO(parkingSessionJpaRepository.save(newParkingSession));
    }

    @Transactional
    public ParkingSessionDTO checkoutVehicle(String licensePlate, BigInteger parkingLotId){
        VehicleEntity vehicle = vehicleService.getByLicensePlate(licensePlate);
        ParkingLotEntity parkingLot = parkingLotService.getByParkingLotId(parkingLotId);

        ParkingSessionEntity parkingSession = getParkingSessionByVehicleAndLotId(vehicle, parkingLot);
        setCheckoutTime(parkingSession);
        parkingLotService.udpateOccupiedSpace(false, parkingLot);

        return mapParkingSessionDTO(parkingSessionJpaRepository.save(parkingSession));
    }

    public List<ParkingSessionDTO> getParkedVehiclesInParkingLot(BigInteger parkingLotId){
        ParkingLotEntity parkingLot = parkingLotService.getByParkingLotId(parkingLotId);
        List<ParkingSessionDTO> parkingSessionDTOs = new ArrayList<>();

        List<ParkingSessionEntity> activeParkingSession = parkingSessionJpaRepository.findByParkingLotAndExitTimeIsNull(parkingLot);

        if(!activeParkingSession.isEmpty()){
            for(ParkingSessionEntity parkingSession: activeParkingSession){
                parkingSessionDTOs.add(mapParkingSessionDTO(parkingSession));
            }
        }

        return parkingSessionDTOs;
    }

    public boolean isVehicleParked(VehicleEntity vehicle){
        return parkingSessionJpaRepository.existsByVehicleAndExitTimeIsNull(vehicle);
    }

    public ParkingSessionEntity generateParkingSessionEntity(VehicleEntity vehicle, ParkingLotEntity parkingLot){
        ParkingSessionEntity parkingSessionEntity = new ParkingSessionEntity();

        parkingSessionEntity.setParkingLot(parkingLot);
        parkingSessionEntity.setVehicle(vehicle);
        parkingSessionEntity.setEntryTime(LocalDateTime.now());

        return parkingSessionEntity;
    }

    public ParkingSessionEntity getParkingSessionByVehicleAndLotId(VehicleEntity vehicle, ParkingLotEntity parkingLot){
        return parkingSessionJpaRepository
                .findByVehicleAndParkingLotAndExitTimeIsNull(vehicle, parkingLot)
                .orElseThrow(() -> new ValidationException("Vehicle " + vehicle.getLicensePlate()
                        + " has no active parking session in parking lot "
                        + parkingLot.getLocation() + "."));
    }

    public void setCheckoutTime(ParkingSessionEntity parkingSession){
        parkingSession.setExitTime(LocalDateTime.now());
    }

    public ParkingSessionDTO mapParkingSessionDTO(ParkingSessionEntity parkingSession){
        return parkingSessionMapper.mapToEntity(parkingSession);
    }
}
