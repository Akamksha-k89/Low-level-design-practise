package FoodDeliveryLld.search;

import FoodDeliveryLld.entity.Restaurant;

import java.util.List;

public interface RestaurantSearchStrategy {
    List<Restaurant> filter(List<Restaurant> restaurant);
}
