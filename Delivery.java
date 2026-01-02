package OrderDeliverySystem;

public abstract class Delivery implements DeliveryInterface{
    private String orderId;
    private int deliveryFee;
    private Customer customer;



    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public int getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(int deliveryFee) {
        this.deliveryFee = deliveryFee;
    }


    public void processOrder() {
        this.deliveryFee = 350;
        System.out.println("Order Placed for: ");
        System.out.println(customer.getItemname());
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
