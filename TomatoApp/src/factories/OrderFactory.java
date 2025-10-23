package factories;


import models.*;
import strategies.PaymentStrategy;

import java.util.List;

public interface OrderFactory {
    Order createOrder(User user, Cart cart, Resturant resturant, List<MenuItem> menuItems, PaymentStrategy paymentStrategy,
                      double total, String orderType);
}
