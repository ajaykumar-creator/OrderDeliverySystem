package OrderDeliverySystem;

public interface CustomerInterface {
    public String getDeliveryType();
    public void setDeliveryType(String deliveryType);
    public String getItemname();
    public void setItemname(String itemname);
    public DeliveryInterface[] getDelivery();
    public void setDelivery(DeliveryInterface[] course);



}
