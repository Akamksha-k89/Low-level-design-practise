package FoodDeliveryLld.search;

import FoodDeliveryLld.entity.Restaurant;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByCityStrategy implements RestaurantSearchStrategy {
    private final String city;

    public SearchByCityStrategy(String city) {
        this.city = city;
    }
    @Override
    public List<Restaurant> filter(List<Restaurant> restaurant) {
        return restaurant.stream().
                filter(r -> r.getAddress().getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

}
