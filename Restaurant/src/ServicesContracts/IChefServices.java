package ServicesContracts;

import Models.*;

import java.util.List;

public interface IChefServices {

    void AddDish(Dish dish);

    boolean EditDish(String dishName , String newDishName , double newPrice);

    List<Order> ViewOrders();

    boolean UpdateOrderStatus(String orderId, OrderStatus orderStatus);

    List<Chef> getChefs();

    Chef getChef(String chefName);
}
