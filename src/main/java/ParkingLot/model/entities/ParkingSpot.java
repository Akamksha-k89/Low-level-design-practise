package ParkingLot.model.entities;

import ParkingLot.model.Vehicle.Vehicle;
import ParkingLot.model.Vehicle.VehicleType;

public class ParkingSpot {
        private String spotId;
        private VehicleType supportedType;
        private Vehicle parkedVehicle;
        private  boolean isAvailable;

        public ParkingSpot(String spotId, VehicleType supportedType){
            this.spotId = spotId;
            this.supportedType = supportedType;
            this.isAvailable = true;
            this.parkedVehicle = null;
        }

        public String getSpotId(){
            return this.spotId;
        }

    public VehicleType getSpotSize() {
        return supportedType;
    }

        public synchronized boolean isAvailable(){
            return isAvailable;
        }

        public synchronized void parkedVehicle(Vehicle vehicle){
            this.parkedVehicle = vehicle;
            isAvailable = true;

        }

        public synchronized void unparkVehicle(){
            this.parkedVehicle = null;
            isAvailable = false;
        }

        public boolean canFitVehicle(Vehicle vehicle) {
            if (!isAvailable) return false;

            switch (vehicle.getVehicleType()) {
                case MOTORCYCLE:
                    return supportedType == VehicleType.MOTORCYCLE;
                case CAR:
                    return supportedType == VehicleType.CAR || supportedType == VehicleType.TRUCK;
                case TRUCK:
                    return supportedType == VehicleType.TRUCK;
                default:
                    return false;
            }
        }
}
