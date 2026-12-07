
interface PaymentGateway {
    void makePayment(double amount);
    void refundPayment(double amount);
}

class UPI implements PaymentGateway {
    String upiId;

    UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("\n--- UPI Payment ---");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("UPI payment successful!");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("UPI Refund Amount: Rs." + amount);
        System.out.println("UPI refund processed!");
    }
}

class CreditCard implements PaymentGateway {
    String cardHolder;

    CreditCard(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("\n--- Credit Card Payment ---");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Credit card payment successful!");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Credit Card Refund Amount: Rs." + amount);
        System.out.println("Credit card refund processed!");
    }
}

class DebitCard implements PaymentGateway {
    String cardHolder;

    DebitCard(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("\n--- Debit Card Payment ---");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Debit card payment successful!");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Debit Card Refund Amount: Rs." + amount);
        System.out.println("Debit card refund processed!");
    }
}

public class PaymentGatewayApp {
    public static void main(String[] args) {

        PaymentGateway p;

        p = new UPI("divya@upi");
        p.makePayment(1000);
        p.refundPayment(200);

        p = new CreditCard("Divya");
        p.makePayment(2500);
        p.refundPayment(500);

        p = new DebitCard("Ravi");
        p.makePayment(1500);
        p.refundPayment(300);
    }
}
