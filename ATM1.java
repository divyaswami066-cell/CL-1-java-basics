
class ATM1 {
    private int accountNumber;
    private int pin;
    private double balance;

    // Parameterized constructor
    ATM1(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // Verify PIN
    boolean verifyPIN(int enteredPIN) {
        return pin == enteredPIN;
    }

    // Withdraw cash
    void withdraw(int enteredPIN, double amount) {
        if (!verifyPIN(enteredPIN)) {
            System.out.println("Incorrect PIN");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Withdrawn Amount: Rs. " + amount);
        }
    }

    // Balance enquiry
    void checkBalance(int enteredPIN) {
        if (!verifyPIN(enteredPIN)) {
            System.out.println("Incorrect PIN");
        } else {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: Rs. " + balance);
        }
    }

    public static void main(String[] args) {
        ATM1 a1 = new ATM1(123456, 1234, 10000);

        // Correct PIN
        a1.checkBalance(1234);
        a1.withdraw(1234, 2000);
        a1.checkBalance(1234);

        // Incorrect PIN
        a1.withdraw(1111, 1000);

        // Invalid amount
        a1.withdraw(1234, -500);

        // Insufficient balance
        a1.withdraw(1234, 20000);
    }
}
