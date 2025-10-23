package models;

import java.util.ArrayList;
import java.util.List;

public class Resturant {
    private  static  int nextResturantId = 1;
    private int resturantId;
    private String name;
    private String location;
    private List<MenuItem> menu= new ArrayList<>();

    public Resturant(String name, String location) {
        this.resturantId = ++resturantId;
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }
    public void addMenuItem(MenuItem item) {
        if(item != null) {
            this.menu.add(item);
        }
    }
}
