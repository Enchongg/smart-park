package com.smartpark.parkinglot;

import com.smartpark.DTO.ParkingLotDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ParkingLotMapper {

    ParkingLotMapper INSTANCE = Mappers.getMapper(ParkingLotMapper.class);

    @Mapping(target = "availableSpaces", expression = "java(parkingLot.getCapacity() - parkingLot.getOccupiedSpaces())")
    ParkingLotDTO mapEntityToDTO(ParkingLotEntity parkingLot);

    @Mapping(target = "occupiedSpaces", constant = "0")
    ParkingLotEntity mapRequestToNewEntity(ParkingLotController.ParkingLotRequest parkingLotRequest);
}
