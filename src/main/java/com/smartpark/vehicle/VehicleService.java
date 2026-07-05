package com.smartpark.vehicle;

import com.smartpark.DTO.VehicleDTO;
import com.smartpark.exception.ResourceNotFoundException;
import com.smartpark.exception.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleJpaRepository vehicleJpaRepository;
    private final VehicleMapper vehicleMapper;

    public VehicleDTO registerNewVehicle(VehicleController.VehicleRequest request){
        if(vehicleAlreadyExists(request.getLicensePlate())){
            throw new ValidationException("Vehicle with license plate " + request.getLicensePlate() + " already exists.");
        }

        VehicleEntity newVehicle = mapRequestToVehicle(request);

        return mapVehicleToDTO(vehicleJpaRepository.save(newVehicle));
    }

    public VehicleEntity getByLicensePlate(String licensePlate){
        return vehicleJpaRepository
                .findById(licensePlate)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle with license plate " + licensePlate + " not found."));
    }

    public boolean vehicleAlreadyExists(String licensePlate){
        return vehicleJpaRepository.existsByLicensePlate(licensePlate);
    }

    public VehicleEntity mapRequestToVehicle(VehicleController.VehicleRequest request){
        return vehicleMapper.mapRequestToEntity(request);
    }

    public VehicleDTO mapVehicleToDTO(VehicleEntity vehicle){
        return vehicleMapper.mapEntityToDTO(vehicle);
    }

}
