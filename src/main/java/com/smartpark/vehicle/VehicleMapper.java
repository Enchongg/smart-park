package com.smartpark.vehicle;

import com.smartpark.DTO.VehicleDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface VehicleMapper {

    VehicleMapper INSTANCE = Mappers.getMapper(VehicleMapper.class);

    VehicleEntity mapRequestToEntity(VehicleController.VehicleRequest request);

    VehicleDTO mapEntityToDTO(VehicleEntity vehicle);
}
