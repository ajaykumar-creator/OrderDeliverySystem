package OrderDeliverySystem;


public class Customer implements CustomerInterface {
    private String deliveryType;
    private String itemname;
    private DeliveryInterface[] Delivery = new DeliveryInterface[2];


    public Customer(String deliveryType, String itemname) {
        this.deliveryType = deliveryType;
        this.itemname = itemname;

    }

    public Customer() {

    }


    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getItemname() {
        return itemname;
    }

    public void setItemname(String itemname) {
        this.itemname = itemname;
    }


    public DeliveryInterface[] getDelivery() {
        return Delivery;
    }

    public void setDelivery(DeliveryInterface[] delivery) {
        Delivery = delivery;
    }
}

