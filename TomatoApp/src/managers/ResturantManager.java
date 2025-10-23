package managers;

import models.MenuItem;
import models.Resturant;

import java.util.ArrayList;
import java.util.List;
//Singleton Class
public class ResturantManager {

    private List<Resturant> resturantList = new ArrayList<>();
    private static ResturantManager instance = null;
    private ResturantManager() {

    }
    public static ResturantManager getInstance() {
        if (instance == null) {
            instance = new ResturantManager();
        }
        return instance;
    }
    public void addResturant(Resturant resturant) {
        resturantList.add(resturant);
    }
    public List<Resturant> searchByLocation(String loc) {
        List<Resturant> result = new ArrayList<>();
        loc = loc.toLowerCase();
        for (Resturant r : resturantList) {
            String rl = r.getLocation().toLowerCase();
            if (rl.equals(loc)) {
                result.add(r);
            }
        }
        return result;
    }

}
