package FoodDeliveryLld.entity;

import java.util.HashMap;
import java.util.Map;

public class Menu {
    private final Map<String,MenuItem> items = new HashMap<>();

    public void addItem(MenuItem item){
        items.put(item.getName(), item);
    }

    public MenuItem getItem(String name){
        return items.get(name);
    }

    public Map<String,MenuItem> getItems(){
        return items;
    }

}
