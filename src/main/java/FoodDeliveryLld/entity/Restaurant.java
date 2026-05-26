package FoodDeliveryLld.entity;

import FoodDeliveryLld.observer.OrderObserver;
import FoodDeliveryLld.order.Order;

import java.util.UUID;

public class Restaurant implements OrderObserver {
    private final String id;
    private final String name;
    private final Address address;
    private final Menu menu;
    public Restaurant(String name, Address address) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
        this.menu = new Menu();
    }

    public void addToMenu(MenuItem menuItem){
        menu.addItem(menuItem);
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Address getAddress(){
        return address;
    }
    public Menu getMenu(){

        return menu;
    }

    @Override
    public void onUpdate(Order order) {
        System.out.printf("---------Notification for Restaurant %s-------\n", getName());
        System.out.printf("---------Order %s has been updated to %s. \n-------\n",order.getId() );
        System.out.printf("---------Notification for Restaurant %s-------\n", getName());

    }
}
