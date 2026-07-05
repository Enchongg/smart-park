package com.smartpark.vehicle;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "VEHICLE")
@Data
public class VehicleEntity {

    @Id
    @Column(unique = true)
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    private String ownerName;

}
