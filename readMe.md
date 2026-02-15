# Parking Lot

### Requirements
- Parking lot should have multiple levels. Each level has multiple car slots.
- Parking lot supports different types of vehicles, bike, car, trucks.
- Each parking lot will accommodate only certain type of vehicle.
- System assigns a ticket and parking spot to vehicle upon entry and release on exit.
- System has to track real time information of parking spots.
- There can be multiple entries and exits.

### DTOs
- ParkingSlot: Abstract class that defines Parking Spots
  - SmallSlot: Parking Slot for bike
  - MediumSlot: Parking Slots for car
  - LargeSlot: Parking Slots for trucks
- ParkingLevel: parkingSlots: []ParkingSpot, entry: int, exit: int
- Vehicle: vehicleNumber: string
  - TwoWheelerVehicle
  - FourWheelerVehicle
  - SixWheelerVehicle
- ParkingLot: parkingLevel: []ParkingLevel