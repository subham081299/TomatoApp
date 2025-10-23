package factories;
import models.*;
import strategies.PaymentStrategy;

import java.util.List;

public class ScheduledOrderFactory implements OrderFactory{
    private String scheduledTime;
    public ScheduledOrderFactory(String scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
    @Override
    public Order createOrder(User user, Cart cart, Resturant resturant, List<MenuItem> menuItems, PaymentStrategy paymentStrategy,
                             double total, String orderType) {
        Order order = null;
        if (orderType.equals("Delivery")) {
            DeliveryOrder deliveryOrder = new DeliveryOrder();
            deliveryOrder.setUserAddress(user.getAddress());
            order = deliveryOrder;
        } else  {
            PickupDeliveryOrder pickupDeliveryOrder = new PickupDeliveryOrder();
            pickupDeliveryOrder.setPickupLocation(user.getAddress());
            order = pickupDeliveryOrder;
        }
        order.setUser(user);
        order.setRestaurant(resturant);
        order.setItems(menuItems);
        order.setPaymentStrategy(paymentStrategy);
        order.setTotal(total);
        return order;


    }
}
