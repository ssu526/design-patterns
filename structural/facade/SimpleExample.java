package structural.facade;

public class SimpleExample {
    public static void main(String[] args) {
        OrderFacade order = new OrderFacade();
        order.placeOrder();
    }
}

// Subsystem classes
class PaymentService {
    void pay() {
        System.out.println("Payment processed");
    }
}

class InventoryService {
    void checkStock() {
        System.out.println("Stock checked");
    }
}

class ShippingService {
    void ship() {
        System.out.println("Order shipped");
    }
}

// facade
class OrderFacade {
    private PaymentService payment = new PaymentService();
    private InventoryService inventory = new InventoryService();
    private ShippingService shipping = new ShippingService();

    public void placeOrder() {
        inventory.checkStock();
        payment.pay();
        shipping.ship();
    }
}