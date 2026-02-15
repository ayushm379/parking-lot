package io.at.learn;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import io.at.learn.parkingLot.ParkingLotSystem;
import io.at.learn.parkingLot.dto.ParkingLot;
import io.at.learn.parkingLot.dto.ParkingTicket;
import io.at.learn.parkingLot.vehicles.Bike;
import io.at.learn.parkingLot.vehicles.Car;
import io.at.learn.parkingLot.vehicles.Truck;
import io.at.learn.parkingLot.vehicles.VehicleSize;
import lombok.SneakyThrows;

public class App {

    @SneakyThrows
    public static void main(String[] args ) throws InterruptedException {
        ParkingLotSystem parkingLotSystem = new ParkingLotSystem();

        // Creating Parking Lot
        Integer parkingLotId = parkingLotSystem.addParkingLot(new ParkingLot(3, 2));
        parkingLotSystem.getParkingLot(parkingLotId).addParkingLevel();
        parkingLotSystem.getParkingLot(parkingLotId).addParkingLevel();
        parkingLotSystem.getParkingLot(parkingLotId).addParkingLevel();

        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(1, 10, VehicleSize.SMALL);
        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(1, 8, VehicleSize.MEDIUM);
        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(1, 5, VehicleSize.LARGE);

        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(2, 5, VehicleSize.SMALL);
        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(2, 3, VehicleSize.MEDIUM);
        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(2, 2, VehicleSize.LARGE);

        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(3, 5, VehicleSize.SMALL);
        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(3, 2, VehicleSize.MEDIUM);
        parkingLotSystem.getParkingLot(parkingLotId).addParkingSlot(3, 1, VehicleSize.LARGE);


        List<Callable<ParkingTicket>> callables = List.of(
                () -> parkingLotSystem.park(new Bike("123")),
                () -> parkingLotSystem.park(new Bike("456")),
                () -> parkingLotSystem.park(new Bike("789")),
                () -> parkingLotSystem.park(new Bike("ABC")),
                () -> parkingLotSystem.park(new Car("DEF")),
                () -> parkingLotSystem.park(new Car("GHI")),
                () -> parkingLotSystem.park(new Car("JKL")),
                () -> parkingLotSystem.park(new Car("MNO")),
                () -> parkingLotSystem.park(new Truck("PQR")),
                () -> parkingLotSystem.park(new Truck("STU")),
                () -> parkingLotSystem.park(new Truck("VWX")),
                () -> parkingLotSystem.park(new Truck("YZA")),
                () -> parkingLotSystem.park(new Truck("BCD"))
        );
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        List<Future<ParkingTicket>> futures = executorService.invokeAll(callables);

        System.out.println("Waiting for all cars to park");
        Thread.sleep(5000);
        System.out.println("Parked all cars");

        futures.stream().map(Future::get).map(parkingLotSystem::getBackVehicle).forEach(System.out::println);

        executorService.close();
    }

}
