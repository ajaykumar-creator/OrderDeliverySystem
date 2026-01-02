package OrderDeliverySystem;

import java.util.Scanner;

public class Main {
    public void main(String[]args) {
        Customer customer1 = new Customer();
        Customer customer2 = new Customer();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the item name-");
        String item1 = sc.nextLine();
        customer1.setItemname(item1);
        System.out.println("Enter delivery type for Customer 1:");
        String type1 = sc.nextLine();
        customer1.setDeliveryType(type1);

        if (customer1.getDeliveryType().equals("Normal")) {
            NormalDelivery normal = new NormalDelivery("avc2",150,customer1);
            DeliveryInterface[] arr = customer1.getDelivery();
            arr[0]=normal;
            normal.processOrder();
            System.out.println("CUSTOMER 1:");
            System.out.println("Delivery Fee: ");
            System.out.println(arr[0].getDeliveryFee());
            System.out.println("Order ID: ");
            System.out.println(normal.getOrderId());
        } else if (customer1.getDeliveryType().equals("Express")){
            ExpressDelivery express = new ExpressDelivery("Abc123", 350,customer1);
            DeliveryInterface[] arr = customer1.getDelivery();
            arr[1]=express;
            express.processOrder();
            System.out.println("CUSTOMER 1:");
            System.out.println("Delivery Fee: ");
            System.out.println(arr[1].getDeliveryFee());
            System.out.println("Order ID: ");
            System.out.println(express.getOrderId());

        }
        else{
            System.out.println("Delivery not available");
        }


        System.out.println("Enter the item name-");
        String item2 = sc.nextLine();
        System.out.println("Enter delivery type for Customer 1:");
        String type2 = sc.nextLine();
        customer2.setDeliveryType(type1);
        if (customer2.getDeliveryType().equals("Normal")) {
            NormalDelivery normal = new NormalDelivery("Abc123", 150,customer2);
            DeliveryInterface[] arr = customer2.getDelivery();
            arr[0]=normal;
            normal.processOrder();
            System.out.println("CUSTOMER 2:");
            System.out.println("Delivery Fee: ");
            System.out.println(arr[0].getDeliveryFee());
            System.out.println("Order ID: ");
            System.out.println(normal.getOrderId());

        }
        else if (customer2.getDeliveryType().equals("Express")){
            ExpressDelivery express = new ExpressDelivery("Abc123", 350,customer2);
            DeliveryInterface[] arr = customer1.getDelivery();
            arr[1]=express;
            express.processOrder();
            System.out.println("CUSTOMER 1:");
            System.out.println("Delivery Fee: ");
            System.out.println(arr[1].getDeliveryFee());
            System.out.println("Order ID: ");
            System.out.println(express.getOrderId());
        }
        else{
            System.out.println("Delivery not available");
        }
    }



}



