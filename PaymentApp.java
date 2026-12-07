
class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing payment...");
    }
}

class UPIPayment extends Payment {
    String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- UPI Payment ---");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs." + amount);
        System.out.println("UPI payment successful!");
    }
}

class CardPayment extends Payment {
    String cardHolder;
    String lastFourDigits;

    CardPayment(double amount, String cardHolder, String lastFourDigits) {
        super(amount);
        this.cardHolder = cardHolder;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- Card Payment ---");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Ending: " + lastFourDigits);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Card payment successful!");
    }
}

class NetBankingPayment extends Payment {
    String bankName;
    String accountHolder;

    NetBankingPayment(double amount, String bankName, String accountHolder) {
        super(amount);
        this.bankName = bankName;
        this.accountHolder = accountHolder;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- Net Banking Payment ---");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Net banking payment successful!");
    }
}

public class PaymentApp {
    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment(500, "divya@upi");
        p.processPayment();

        p = new CardPayment(1200, "Divya", "1234");
        p.processPayment();

        p = new NetBankingPayment(2000, "SBI", "Divya");
        p.processPayment();
    }
}
