package com.smartpark.DTO;

import com.smartpark.parkinglot.ParkingLotEntity;
import com.smartpark.vehicle.VehicleEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Data
public class ParkingSessionDTO {

    private Long id;

    private ParkingLotDTO parkingLot;

    private VehicleDTO vehicle;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

}
