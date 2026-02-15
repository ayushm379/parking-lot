package io.at.learn.parkingLot.vehicles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Vehicle {

    private String vehicleNumber;
    private VehicleSize vehicleSize;

}
