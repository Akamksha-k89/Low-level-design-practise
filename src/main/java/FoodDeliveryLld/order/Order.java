package FoodDeliveryLld.order;

import FoodDeliveryLld.entity.Customer;
import FoodDeliveryLld.entity.DeliveryAgent;
import FoodDeliveryLld.entity.Restaurant;
import FoodDeliveryLld.observer.OrderObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String Id;
    private final Customer customer;
    private final Restaurant restaurant;
    private final List<OrderItem> items;
    private OrderStatus status;
    private DeliveryAgent deliveryAgent;
    private final List<OrderObserver> observers = new ArrayList<>();

    public Order(Customer customer, Restaurant restaurant, List<OrderItem> items) {
        this.Id = UUID.randomUUID().toString();
        this.customer = customer;
        this.restaurant = restaurant;
        this.items = items;
        this.status = OrderStatus.PENDING;
        addObserver(customer);
        addObserver(restaurant);
    }

    public String getId()
    {
        return Id;
    }
    public OrderStatus getStatus()
    {
        return status;
    }
    public Customer getCustomer()
    {
        return customer;
    }
    public Restaurant getRestaurant() {
        return restaurant;
    }
    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }
    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.onUpdate(this);
        }
    }
    public void setStatus(OrderStatus newStatus) {
        if(this.status != newStatus){
            this.status = newStatus;
            notifyObservers();
        }
    }
    public boolean cancelOrder(){
        if(this.status == OrderStatus.PENDING){
            setStatus(OrderStatus.CANCELLED);
            return true;
        }
        return false;
    }

    public void assignDeliveryAgent(DeliveryAgent agent) {
        this.deliveryAgent = agent;
        addObserver(agent);
        agent.setAvailable(false); // Mark agent as busy
    }


}
