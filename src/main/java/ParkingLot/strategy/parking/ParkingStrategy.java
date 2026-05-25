package ParkingLot.strategy.parking;

import ParkingLot.model.Vehicle.Vehicle;
import ParkingLot.model.entities.ParkingFloor;
import ParkingLot.model.entities.ParkingSpot;

import java.util.Optional;
import java.util.List;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
