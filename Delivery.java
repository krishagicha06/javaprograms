/*5. Food Delivery Partner

Setup:

Create a class DeliveryPartner with method deliverOrder().

Create subclasses:

* BikeDelivery → override deliverOrder() to print:
    "Order delivered by Bike."
* DroneDelivery → override deliverOrder() to print:
    "Order delivered by Drone."

Task:
Store a DroneDelivery object inside a DeliveryPartner reference and deliver an order.*/
class DeliveryPartner {
    public void deliverOrder() {
        System.out.println("Order delivered by general delivery partner.");
    }
}

class BikeDelivery extends DeliveryPartner {
    public void deliverOrder() {
        System.out.println("Order delivered by Bike.");
    }
}

class DroneDelivery extends DeliveryPartner {
    public void deliverOrder() {
        System.out.println("Order delivered by Drone.");
    }
}

public class Delivery {
    public static void main(String[] args) {
        DeliveryPartner partner = new DroneDelivery();
        
        partner.deliverOrder();
    }
}