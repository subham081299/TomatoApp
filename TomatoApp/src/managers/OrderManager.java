package managers;

import models.Order;

import java.util.ArrayList;
import java.util.List;

//Singleton Class
public class OrderManager {

    private static OrderManager instance = null;
    private List<Order> orderList = new ArrayList<>();
    private OrderManager() {
    }
    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }
    public void addOrder(Order order) {
        orderList.add(order);
    }
    public void listOrders() {
        System.out.println("----ALL ORDERS----");
        for (Order order : orderList) {
            System.out.println("Order ID: " + order.getOrderId() + " | Type: " + order.getType() + " | Total: Rs" + order.getTotal()+" | Scheduled At: "+order.getScheduled());
        }
    }

}
