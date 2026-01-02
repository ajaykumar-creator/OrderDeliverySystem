package OrderDeliverySystem;

public class ExpressDelivery extends Delivery {



    public ExpressDelivery(String orderId,int deliveryFee,Customer customer){
        this.setOrderId(orderId);
        this.setDeliveryFee(deliveryFee);
        this.setCustomer(customer);
    }
    public ExpressDelivery(){

    }


}
