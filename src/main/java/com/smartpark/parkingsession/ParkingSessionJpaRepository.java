package com.smartpark.parkingsession;

import com.smartpark.parkinglot.ParkingLotEntity;
import com.smartpark.vehicle.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

public interface ParkingSessionJpaRepository extends JpaRepository <ParkingSessionEntity, BigInteger>{

    boolean existsByVehicleAndExitTimeIsNull(VehicleEntity vehicle);

    Optional<ParkingSessionEntity> findByVehicleAndParkingLotAndExitTimeIsNull(VehicleEntity vehicle, ParkingLotEntity parkingLot);

    List<ParkingSessionEntity> findByParkingLotAndExitTimeIsNull(ParkingLotEntity parkingLot);

}
