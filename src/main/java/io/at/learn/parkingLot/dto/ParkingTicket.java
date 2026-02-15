package io.at.learn.parkingLot.dto;

import java.time.LocalDateTime;

public record ParkingTicket (
    String vehicleNumber,
    int parkingLotId,
    int parkingLotLevel,
    int parkingSpotId,
    LocalDateTime startDate
) {}
