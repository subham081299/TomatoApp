package models;

public class PickupDeliveryOrder extends Order{
    private  String pickupLocation;
    public PickupDeliveryOrder()
    {
        pickupLocation = "";
    }
    @Override
    public  String getType(){
        return "Pickup";
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }
}
