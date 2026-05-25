package ParkingLot.strategy.fee;

import ParkingLot.model.entities.ParkingTicket;

public interface FeeStrategy {
    double calculateFee(ParkingTicket ticket);
}
