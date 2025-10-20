package Services;

import Models.DeliveryGuy;
import Models.Order;
import Models.OrderStatus;
import ServicesContracts.IDeliveryService;

import java.util.List;

public class DeliveryService implements IDeliveryService {
    @Override
    public List<Order> ViewOrders() {
        return List.of();
    }

    @Override
    public boolean UpdateOrderStatus(String orderId, OrderStatus orderStatus) {
        return false;
    }

    @Override
    public List<DeliveryGuy> getDeliveryGuys() {
        return List.of();
    }
}
