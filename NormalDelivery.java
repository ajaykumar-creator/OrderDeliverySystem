package OrderDeliverySystem;

public class NormalDelivery extends Delivery{



    public NormalDelivery(String orderId,int deliveryFee,Customer customer){
        this.setOrderId(orderId);
        this.setDeliveryFee(deliveryFee);
        this.setCustomer(customer);
    }
    public NormalDelivery(){

    }


}
