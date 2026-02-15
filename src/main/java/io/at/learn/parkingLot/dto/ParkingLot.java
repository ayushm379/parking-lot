package io.at.learn.parkingLot.dto;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import io.at.learn.parkingLot.vehicles.VehicleSize;
import lombok.Data;

@Data
public class ParkingLot {

    private List<ParkingLevel> parkingLevelList;
    private int entries;
    private int exits;

    public ParkingLot(int entries, int exits) {
        this.parkingLevelList = new CopyOnWriteArrayList<>();
        this.entries = entries;
        this.exits = exits;
    }

    public ParkingLevel getParkingLevel(int level) throws RuntimeException {
        int index = level - 1;
        if(this.getParkingLevelList().size() <= index || index < 0)
            throw new RuntimeException("Level not present!");
        return this.getParkingLevelList().get(index);
    }

    public void addParkingLevel() {
        ParkingLevel parkingLevel = new ParkingLevel();
        this.parkingLevelList.add(parkingLevel);
    }

    public void addParkingSlot(int level, int slots, VehicleSize vehicleSize) {
        this.getParkingLevel(level).getParkingSlotList().addAll(
                IntStream.range(0, slots).mapToObj(i -> ParkingSlotFactory.getParkingSlot(vehicleSize, i)).collect(Collectors.toList())
        );
    }

}
