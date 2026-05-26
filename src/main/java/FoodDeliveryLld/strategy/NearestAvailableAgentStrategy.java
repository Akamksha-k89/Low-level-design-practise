package FoodDeliveryLld.strategy;

import FoodDeliveryLld.entity.Address;
import FoodDeliveryLld.entity.DeliveryAgent;
import FoodDeliveryLld.order.Order;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestAvailableAgentStrategy implements DeliveryAssignmentStrategy {
    @Override
    public Optional<DeliveryAgent> findAgent(Order order, List<DeliveryAgent> availableAgents){
        Address restaurantAddress = order.getRestaurant().getAddress();
        Address customerAddress = order.getCustomer().getAddress();

        return availableAgents.stream().filter(DeliveryAgent::isAvailable).min(Comparator.comparingDouble(agent->calculateTotalDistance(agent,restaurantAddress,customerAddress)));
    }

    private double calculateTotalDistance(DeliveryAgent agent,Address restaurantAddress,Address customerAddress){
        double agentToRestaurantDist = agent.getCurrentLocation().distanceTo(restaurantAddress);
        double restuarantToCustomerDist =  restaurantAddress.distanceTo(customerAddress);
        return agentToRestaurantDist + restuarantToCustomerDist;
    }
}
