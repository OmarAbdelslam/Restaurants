package Services;
import DBWork.*;
import Models.*;
import ServicesContracts.IChefServices;
import ServicesContracts.Registerable;

import java.util.*;


public class ChefService implements IChefServices, Registerable {


    @Override
    public void AddDish(Dish dish) {

        if(dish != null) DB.dishes.add(dish);
        else System.out.println("Dish Not Selected");
    }

    @Override
    public boolean EditDish(String dishName, String newDishName, double newPrice) {
        if(dishName == null) return false;
        if(dishName != null)
        {
            ArrayList<Dish> dishes = (ArrayList<Dish>) DB.dishes;
            for(Dish d : dishes)
            {
                if(dishName.equals(d.getName())){
                    d.setName(newDishName);
                    d.setPrice(newPrice);
                    break;
                }
            }
        }
        return false;
    }

    @Override
    public List<Order> ViewOrders() {
        return DB.orders;
    }

    @Override
    public boolean UpdateOrderStatus(String orderId, OrderStatus orderStatus) {

        if(orderId == null) return false;
        if(orderStatus != null)
        {
            ArrayList<Order> orders = (ArrayList<Order>) DB.orders;
            for(Order O : orders)
            {
                if(orderId.equals(O.getOrderID())){
                    O.setOrderStatus(orderStatus);
                    break;
                }
            }
        }
        return false;
    }

    @Override
    public List<Chef> getChefs() {
        return DB.chefs;
    }

    public Chef getChef(String username) {
        if(username  == null) return null;
        Chef obj= DB.chefs.stream().filter(chef -> chef.getUsername().equals(username))
                .findFirst().orElse(null);
        if(obj == null) return null;

        return obj;
    }

    @Override
    public void register(User user) {
//        if(username == null || password > 0 || confirmPassword > 0) return;
//        Chef chef = new Chef();
//        chef.setUsername(username);
//        chef.setPassword(password);
//        DB.chefs.add(chef);
    }
}
