package models;

import java.util.List;

public class Cart {
    private Resturant resturant;
    private List<MenuItem> menuItems = new java.util.ArrayList<>();

    public Cart(){
        resturant=null;
    }

    public void addItem(MenuItem item){
        this.menuItems.add(item);
    }
    public double getTotalPrice(){
        double total=0.0;
        for(MenuItem item: menuItems){
            total+=item.getPrice();
        }
        return total;
    }

    public  void clearCart(){
        this.menuItems.clear();
        this.resturant=null;
    }

    public boolean isEmpty(){
        return this.menuItems.isEmpty();
    }

    public Resturant getResturant() {
        return resturant;
    }

    public void setResturant(Resturant resturant) {
        this.resturant = resturant;
    }

    public List<MenuItem> getItems() {
        return menuItems;
    }

    public void setMenuItems(List<MenuItem> menuItems) {
        this.menuItems = menuItems;
    }
}
