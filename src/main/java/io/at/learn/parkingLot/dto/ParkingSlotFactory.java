package io.at.learn.parkingLot.dto;

import io.at.learn.parkingLot.vehicles.VehicleSize;

import java.util.Map;
import java.util.function.Function;

public class ParkingSlotFactory {

    private static final Map<VehicleSize, Function<Integer, ParkingSlot>> MAP = Map.of(
            VehicleSize.SMALL, SmallParkingSlot::new,
            VehicleSize.MEDIUM, MediumParkingSlot::new,
            VehicleSize.LARGE, LargeParkingSlot::new
    );

    public static ParkingSlot getParkingSlot(VehicleSize vehicleSize, int id) {
        Function<Integer, ParkingSlot> function = MAP.get(vehicleSize);
        if (function == null) {
            throw new IllegalArgumentException("Unknown parking slot type");
        }
        return function.apply(id);
    }

}
