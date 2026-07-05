package com.smartpark.parkinglot;

import com.smartpark.DTO.ParkingLotDTO;
import com.smartpark.exception.ResourceNotFoundException;
import com.smartpark.exception.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
@RequiredArgsConstructor
public class ParkingLotService {

    private final ParkingLotJpaRepository parkingLotJpaRepository;
    private final ParkingLotMapper parkingLotMapper;

    public ParkingLotDTO registerParkingLot(ParkingLotController.ParkingLotRequest parkingLotRequest){
        if(locationAlreadyExist(parkingLotRequest.getLocation())){
            throw new ValidationException("Parking lot at " + parkingLotRequest.getLocation() + " already exists.");
        }

        ParkingLotEntity newParkingLot = mapRequestToParkingLot(parkingLotRequest);

        return mapParkingLotToDTO(parkingLotJpaRepository.save(newParkingLot));
    }

    public ParkingLotDTO getParkingLotById(BigInteger parkingLotId){
        ParkingLotEntity parkingLot = getByParkingLotId(parkingLotId);

        return mapParkingLotToDTO(parkingLot);
    }

    public void udpateOccupiedSpace(boolean isCheckin, ParkingLotEntity parkingLot){
        if(isCheckin){
            incrementOccupiedSpace(parkingLot);
        }else{
            decrementOccupiedSpace(parkingLot);
        }

        parkingLotJpaRepository.save(parkingLot);
    }

    public void incrementOccupiedSpace(ParkingLotEntity parkingLot){
        int updatedOccupiedSpace =  parkingLot.getOccupiedSpaces() + 1;
        parkingLot.setOccupiedSpaces(updatedOccupiedSpace);
    }

    public void decrementOccupiedSpace(ParkingLotEntity parkingLot){
        int updatedOccupiedSpace =  parkingLot.getOccupiedSpaces() - 1;
        parkingLot.setOccupiedSpaces(updatedOccupiedSpace);
    }

    public ParkingLotEntity getByParkingLotId(BigInteger lotId){
        return parkingLotJpaRepository
                .findById(lotId)
                .orElseThrow(() -> new ResourceNotFoundException("Parking lot with id " + lotId + " not found."));
    }

    public static boolean isParkingLotFull(ParkingLotEntity parkingLot){
        return parkingLot.getCapacity() == parkingLot.getOccupiedSpaces();
    }

    public boolean locationAlreadyExist(String location){
        return parkingLotJpaRepository.existsByLocation(location);
    }

    public ParkingLotEntity mapRequestToParkingLot(ParkingLotController.ParkingLotRequest request){
        return parkingLotMapper.mapRequestToNewEntity(request);
    }

    public ParkingLotDTO mapParkingLotToDTO(ParkingLotEntity parkingLot){
        return parkingLotMapper.mapEntityToDTO(parkingLot);
    }

}
