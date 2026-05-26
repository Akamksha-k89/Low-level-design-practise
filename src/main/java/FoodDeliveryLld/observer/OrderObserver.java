package FoodDeliveryLld.observer;

import FoodDeliveryLld.order.Order;

public interface OrderObserver {
    void onUpdate(Order order);
}
