package ParkingLot;

import ParkingLot.model.Vehicle.Vehicle;
import ParkingLot.model.entities.ParkingFloor;
import ParkingLot.model.entities.ParkingSpot;
import ParkingLot.model.entities.ParkingTicket;
import ParkingLot.strategy.fee.FeeStrategy;
import ParkingLot.strategy.fee.FlatRateFeeStrategy;
import ParkingLot.strategy.parking.BestFitStrategy;
import ParkingLot.strategy.parking.ParkingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {
    private static ParkingLot instance;
    private FeeStrategy feeStrategy;
    private ParkingStrategy parkingStrategy;
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final Map<String, ParkingTicket> activeTickets;

    private ParkingLot(){
        this.feeStrategy = new FlatRateFeeStrategy();
        this.parkingStrategy = new BestFitStrategy();
        this.activeTickets = new ConcurrentHashMap<>();
    }

    public static synchronized ParkingLot getInstance(){
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }
    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public void setFeeStrategy (FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot> availableSpot = parkingStrategy.findSpot(floors, vehicle);
        if (availableSpot.isPresent()) {
            ParkingSpot spot = availableSpot.get();
            spot.parkedVehicle(vehicle);
            ParkingTicket ticket = new ParkingTicket(vehicle, spot);
            activeTickets.put(vehicle.getLicensePlate(), ticket);
            System.out.printf("%s parked at %s. Ticket: %s\n", vehicle.getLicensePlate(), spot.getSpotId(), ticket.getTicketId());
            return Optional.of(ticket);
        }
        System.out.println("No available spot for " + vehicle.getLicensePlate());
        return Optional.empty();
    }

    public Optional<Double> unparkVehicle(String licenseNumber) {
        ParkingTicket ticket = activeTickets.remove(licenseNumber);
        if (ticket == null) {
            System.out.println("Ticket not found");
            return Optional.empty();
        }

        ticket.setExitTimeStamp();
        ticket.getSpot().unparkVehicle();

        Double parkingFee = feeStrategy.calculateFee(ticket);

        return Optional.of(parkingFee);
    }

}
