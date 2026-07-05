package com.smartpark.DTO;

import com.smartpark.vehicle.VehicleType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class VehicleDTO {

    private String licensePlate;

    private VehicleType type;

    private String ownerName;

}
