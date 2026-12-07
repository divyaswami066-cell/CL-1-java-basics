
class BankAccount{
    int accountNumber;
    String accountHolderName;
    double balance;

    // Constructor
    BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful: Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw money
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful: Rs. " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Display account details and balance
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: Rs. " + balance);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        // Create multiple bank account objects
        BankAccount account1 = new BankAccount(101, "Divya", 5000);
        BankAccount account2 = new BankAccount(102, "Priya", 3000);

        // First account operations
        account1.displayBalance();
        account1.deposit(2000);
        account1.withdraw(1500);
        account1.displayBalance();

        // Second account operations
        account2.displayBalance();
        account2.withdraw(4000);
        account2.deposit(1000);
        account2.displayBalance();
    }
}
