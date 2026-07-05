package com.smartpark.parkinglot;

import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface ParkingLotJpaRepository extends JpaRepository<ParkingLotEntity, BigInteger>{

    boolean existsByLocation(String location);

}
