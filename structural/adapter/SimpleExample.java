package structural.adapter;

public class SimpleExample {
    public static void main(String[] args) {
        LegacyPaymentGateway legacyPaymentGateway = new LegacyPaymentGateway();
        PaymentProcessor processor = new PaymentAdapter(legacyPaymentGateway);
        processor.pay(100);
    }
}


// Target interface
interface PaymentProcessor {
    void pay(double amount);
}

// Adapte (existing incompatible class)
class LegacyPaymentGateway {
    public void makePayment(double value) {
        System.out.println("Processing payment: $" + value);
    }
}

// Adatper
class PaymentAdapter implements PaymentProcessor {
    private LegacyPaymentGateway legacyPaymentGateway;

    public PaymentAdapter(LegacyPaymentGateway legacyPaymentGateway) {
        this.legacyPaymentGateway = legacyPaymentGateway;
    }

    @Override
    public void pay(double amount) {
        // Translate interface
        legacyPaymentGateway.makePayment(amount);
    }
}