
class DigitalWallet {

    private int userId;
    private String username;
    private double walletBalance;

    // Constructor
    DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;
        this.walletBalance = walletBalance;
    }

    // Add money to wallet
    void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Enter a positive amount.");
        } else {
            walletBalance += amount;
            System.out.println("Money added successfully: Rs." + amount);
            System.out.println("Wallet Balance: Rs." + walletBalance);
        }
    }

    // Make payment from wallet
    void makePayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
        } else if (amount > walletBalance) {
            System.out.println("Payment failed! Insufficient balance.");
        } else {
            walletBalance -= amount;
            System.out.println("Payment successful: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + walletBalance);
        }
    }

    // Display wallet details
    void displayDetails() {
        System.out.println("\n--- Digital Wallet Details ---");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: Rs." + walletBalance);
    }

    public static void main(String[] args) {
        DigitalWallet w1 = new DigitalWallet(101, "Divya", 1000.0);

        w1.displayDetails();

        w1.addMoney(500.0);

        w1.makePayment(300.0);

        w1.makePayment(2000.0);

        w1.addMoney(-100.0);

        w1.displayDetails();
    }
}
