package com.smartpark.parkingsession;

import com.smartpark.DTO.ParkingLotDTO;
import com.smartpark.DTO.ParkingSessionDTO;
import com.smartpark.DTO.VehicleDTO;
import com.smartpark.parkinglot.ParkingLotMapper;
import com.smartpark.vehicle.VehicleMapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = {
        VehicleMapper.class,
        ParkingLotMapper.class
})
public interface ParkingSessionMapper {

    ParkingSessionMapper INSTANCE = Mappers.getMapper(ParkingSessionMapper.class);

    ParkingSessionDTO mapToEntity(ParkingSessionEntity parkingSession);

}
