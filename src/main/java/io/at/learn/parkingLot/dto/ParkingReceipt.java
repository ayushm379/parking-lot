package io.at.learn.parkingLot.dto;

import java.time.LocalDateTime;

public record ParkingReceipt(
        String vehicleNumber,
        LocalDateTime startDate,
        LocalDateTime endDate,
        int amountInRupees
) {}
