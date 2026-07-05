package com.smartpark.DTO;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigInteger;

@Data
public class ParkingLotDTO {

    private Long parkingLotId;

    private String location;

    private int capacity;

    private int occupiedSpaces;

    private int availableSpaces;

}
