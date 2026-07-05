package com.smartpark.parkingsession;

import com.smartpark.parkinglot.ParkingLotEntity;
import com.smartpark.vehicle.VehicleEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Table(name = "PARKING_SESSION")
@Data
public class ParkingSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "parking_lot_id")
    private ParkingLotEntity parkingLot;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private VehicleEntity vehicle;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

}
