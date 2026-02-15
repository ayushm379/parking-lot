package io.at.learn.parkingLot.dto;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ParkingLevel {

    private List<ParkingSlot> parkingSlotList;

    public ParkingLevel() {
        this.parkingSlotList = new CopyOnWriteArrayList<>();
    }

}
