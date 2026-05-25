package ParkingLot.strategy.parking;

import ParkingLot.model.Vehicle.Vehicle;
import ParkingLot.model.entities.ParkingFloor;
import ParkingLot.model.entities.ParkingSpot;

import java.util.List;
import java.util.Optional;

public class NearestFirstStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for(ParkingFloor parkingFloor : floors){
            Optional<ParkingSpot> spot = parkingFloor.findAvailableSpot(vehicle);
            if(spot.isPresent()){
                return spot;
            }
        }
        return Optional.empty();
    }
}
