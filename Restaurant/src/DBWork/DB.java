package DBWork;

import Models.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

public class DB {

    public static Collection<Customer> customers = new HashSet<Customer>();

    public static List<Order> orders = new ArrayList<Order>();

    public static List<Dish> dishes = new ArrayList<Dish>();

    public static List<Chef> chefs = new ArrayList<Chef>();

    public static List<DeliveryGuy> DeliveryGuys = new ArrayList<DeliveryGuy>();

}
