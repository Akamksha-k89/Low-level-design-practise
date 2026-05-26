package FoodDeliveryLld.strategy;

import FoodDeliveryLld.entity.DeliveryAgent;
import FoodDeliveryLld.order.Order;

import java.util.List;
import java.util.Optional;

public interface DeliveryAssignmentStrategy {
    Optional<DeliveryAgent> findAgent(Order order, List<DeliveryAgent> availableAgents);
}
