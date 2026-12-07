
class Account {
    int accountNumber;
    String holderName;
    double balance;

    // Parent class constructor
    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }

    double calculateBenefit() {
        return 0;
    }
}

class SavingsAccount extends Account {
    SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateBenefit() {
        return balance * 0.04;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Savings Account ---");
        super.displayDetails();
        System.out.println("Annual Interest (4%): Rs." + calculateBenefit());
    }
}

class CurrentAccount extends Account {
    CurrentAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateBenefit() {
        return 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Current Account ---");
        super.displayDetails();
        System.out.println("Annual Service Charge: Rs." + calculateBenefit());
    }
}

class FixedDepositAccount extends Account {
    int years;

    FixedDepositAccount(int accountNumber, String holderName,
                        double balance, int years) {
        super(accountNumber, holderName, balance);
        this.years = years;
    }

    @Override
    double calculateBenefit() {
        return balance * 0.07 * years;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Fixed Deposit Account ---");
        super.displayDetails();
        System.out.println("Deposit Period: " + years + " years");
        System.out.println("Simple Interest (7%): Rs." + calculateBenefit());
    }
}

public class BankAccountTypes {
    public static void main(String[] args) {
        SavingsAccount s1 =
            new SavingsAccount(101, "Ravi", 10000);

        CurrentAccount c1 =
            new CurrentAccount(102, "Sita", 20000);

        FixedDepositAccount f1 =
            new FixedDepositAccount(103, "Arun", 50000, 2);

        s1.displayDetails();
        c1.displayDetails();
        f1.displayDetails();
    }
}
