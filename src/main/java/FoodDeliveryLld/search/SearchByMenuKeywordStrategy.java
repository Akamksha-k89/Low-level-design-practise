package FoodDeliveryLld.search;

import FoodDeliveryLld.entity.Restaurant;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByMenuKeywordStrategy implements RestaurantSearchStrategy {
    private String keyword;
    public SearchByMenuKeywordStrategy(String keyword){
        this.keyword=keyword;
    }
    @Override
    public List<Restaurant> filter(List<Restaurant> allRestaurants) {
        String lowerKeyword = keyword.toLowerCase().trim();
        return allRestaurants.stream()
                .filter(r -> r.getMenu().getItems().values().stream()
                        .anyMatch(item -> item.getName() != null &&
                                item.getName().toLowerCase().contains(lowerKeyword)))
                .collect(Collectors.toList());
    }
}
