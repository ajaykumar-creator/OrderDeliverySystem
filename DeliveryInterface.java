package OrderDeliverySystem;

public interface DeliveryInterface {
    public String getOrderId();
    public void setOrderId(String orderId) ;
    public int getDeliveryFee() ;
    public void setDeliveryFee(int deliveryFee);
    public void processOrder();
    public Customer getCustomer();
    public void setCustomer(Customer customer);
}
