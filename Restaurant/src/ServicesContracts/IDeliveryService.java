package ServicesContracts;

import Models.DeliveryGuy;
import Models.Order;
import Models.OrderStatus;

import java.util.List;

public interface IDeliveryService {

    List<Order> ViewOrders();

    boolean UpdateOrderStatus(String orderId, OrderStatus orderStatus);

    List<DeliveryGuy> getDeliveryGuys();

}
