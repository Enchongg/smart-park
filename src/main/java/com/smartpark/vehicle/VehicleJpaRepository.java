package com.smartpark.vehicle;

import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface VehicleJpaRepository extends JpaRepository <VehicleEntity, String> {

    boolean existsByLicensePlate(String licensePlate);

}
