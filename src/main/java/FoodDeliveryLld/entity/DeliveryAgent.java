package FoodDeliveryLld.entity;

import FoodDeliveryLld.order.Order;

import java.util.concurrent.atomic.AtomicBoolean;

public class DeliveryAgent extends User {
    private final AtomicBoolean isAvailable = new AtomicBoolean(true);
    private Address currentLocation;
    public DeliveryAgent(String name, String phone,Address currentLocation) {
       super(name, phone);
        this.currentLocation = currentLocation;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable.set(isAvailable);
    }

    public synchronized boolean isAvailable() {
        return isAvailable.get();
    }
    public void setCurrentLocation(Address currentLocation) {
        this.currentLocation = currentLocation;
    }
    public Address getCurrentLocation() {
        return currentLocation;
    }
    @Override
    public void onUpdate(Order order){
        System.out.printf("---------Notification for DeliveryAgent %s-------\n", getName());
        System.out.printf("--Order %s is now %s.\n-------\n", order.getId());
        System.out.println("---------------------------------------------------\n");
    }
}
