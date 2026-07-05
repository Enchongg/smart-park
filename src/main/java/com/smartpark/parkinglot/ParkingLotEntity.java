package com.smartpark.parkinglot;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;

@Entity
@Table(name = "PARKING_LOT")
@Data
public class ParkingLotEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parkingLotId;

    private String location;

    private int capacity;

    private int occupiedSpaces;

}
