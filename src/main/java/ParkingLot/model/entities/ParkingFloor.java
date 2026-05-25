package ParkingLot.model.entities;
import ParkingLot.model.Vehicle.Vehicle;
import ParkingLot.model.Vehicle.VehicleType;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParkingFloor {
    private final int floorNumber;
    private final Map<String,ParkingSpot> spots;

    public ParkingFloor(int floorNumber){
        this.floorNumber = floorNumber;
        spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(), spot);
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle){
        return spots.values().stream()
                             .filter(spot -> spot.isAvailable() && spot.canFitVehicle(vehicle))
                             .sorted(Comparator.comparing(ParkingSpot::getSpotSize))
                             .findFirst();

    }

    public void displayAvailability() {
        System.out.printf("--- Floor %d Availability ---\n", floorNumber);
        Map<VehicleType, Long> availableCounts = spots.values().stream()
                .filter(spot -> spot.isAvailable())
                .collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));

        for (VehicleType size : VehicleType.values()) {
            System.out.printf("  %s spots: %d\n", size, availableCounts.getOrDefault(size, 0L));
        }
    }
}
