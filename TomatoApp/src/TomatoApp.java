
import java.util.List;
import models.*;
import managers.*;
import strategies.*;
import factories.*;
import services.NotificationService;

public class TomatoApp {

    public TomatoApp() {
        initializeResturants();
    }

    public void initializeResturants() {
        Resturant Resturant1 = new Resturant("Bikaner", "Delhi");
        Resturant1.addMenuItem(new MenuItem("P1", "Chole Bhature", 120));
        Resturant1.addMenuItem(new MenuItem("P2", "Samosa", 15));

        Resturant Resturant2 = new Resturant("Haldiram", "Kolkata");
        Resturant2.addMenuItem(new MenuItem("P1", "Raj Kachori", 80));
        Resturant2.addMenuItem(new MenuItem("P2", "Pav Bhaji", 100));
        Resturant2.addMenuItem(new MenuItem("P3", "Dhokla", 50));

        Resturant Resturant3 = new Resturant("Saravana Bhavan", "Chennai");
        Resturant3.addMenuItem(new MenuItem("P1", "Masala Dosa", 90));
        Resturant3.addMenuItem(new MenuItem("P2", "Idli Vada", 60));
        Resturant3.addMenuItem(new MenuItem("P3", "Filter Coffee", 30));

        ResturantManager ResturantManager = managers.ResturantManager.getInstance();
        ResturantManager.addResturant(Resturant1);
        ResturantManager.addResturant(Resturant2);
        ResturantManager.addResturant(Resturant3);
    }

    public List<Resturant> searchResturants(String location) {
        return ResturantManager.getInstance().searchByLocation(location);
    }

    public void selectResturant(User user, Resturant Resturant) {
        Cart cart = user.getCart();
        cart.setResturant(Resturant);
    }

    public void addToCart(User user, String itemCode) {
        Resturant Resturant = user.getCart().getResturant();
        if (Resturant == null) {
            System.out.println("Please select a Resturant first.");
            return;
        }
        for (MenuItem item : Resturant.getMenu()) {
            if (item.getCode().equals(itemCode)) {
                user.getCart().addItem(item);
                break;
            }
        }
    }

    public Order checkoutNow(User user, String orderType, PaymentStrategy paymentStrategy) {
        return checkout(user, orderType, paymentStrategy, new NowOrderFactory());
    }

    public Order checkoutScheduled(User user, String orderType, PaymentStrategy paymentStrategy, String scheduleTime) {
        return checkout(user, orderType, paymentStrategy, new ScheduledOrderFactory(scheduleTime));
    }

    public Order checkout(User user, String orderType, PaymentStrategy paymentStrategy, OrderFactory orderFactory) {
        if (user.getCart().isEmpty()) return null;

        Cart userCart = user.getCart();
        Resturant orderedResturant = userCart.getResturant();
        List<MenuItem> itemsOrdered = userCart.getItems();
        double totalCost = userCart.getTotalPrice();

        Order order = orderFactory.createOrder(user, userCart, orderedResturant, itemsOrdered, paymentStrategy, totalCost, orderType);
        OrderManager.getInstance().addOrder(order);
        return order;
    }

    public void payForOrder(User user, Order order) {
        boolean isPaymentSuccess = order.processPayment();

        if (isPaymentSuccess) {
            NotificationService.notify(order);
            user.getCart().clearCart();
        }
    }

    public void printUserCart(User user) {
        System.out.println("Items in cart:");
        System.out.println("------------------------------------");
        for (MenuItem item : user.getCart().getItems()) {
            System.out.println(item.getCode() + " : " + item.getName() + " : ₹" + item.getPrice());
        }
        System.out.println("------------------------------------");
        System.out.println("Grand total : ₹" + user.getCart().getTotalPrice());
    }
}
