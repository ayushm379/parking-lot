package io.at.learn.parkingLot;

import io.at.learn.parkingLot.dto.ParkingLot;
import io.at.learn.parkingLot.dto.ParkingReceipt;
import io.at.learn.parkingLot.dto.ParkingTicket;
import io.at.learn.parkingLot.vehicles.Vehicle;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Data
@AllArgsConstructor
public class ParkingLotSystem {

    private Map<Integer, ParkingLot> parkingLots;

    public ParkingLotSystem() {
        this.parkingLots = new ConcurrentHashMap<>();
    }

    public Integer addParkingLot(ParkingLot parkingLot) {
        Integer parkingLotId = parkingLots.size() + 1;
        parkingLots.put(parkingLotId, parkingLot);
        return parkingLotId;
    }

    public ParkingLot getParkingLot(Integer parkingLotId) {
        return parkingLots.getOrDefault(parkingLotId, null);
    }

    public ParkingTicket park(Vehicle vehicle) {
        return null;
    }

    public ParkingReceipt getBackVehicle(ParkingTicket parkingTicket) {
        return null;
    }

}
