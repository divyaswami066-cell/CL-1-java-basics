import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Account balance: ");
        double balance = sc.nextDouble();

        System.out.print("Withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0)
            System.out.println("Invalid amount");
        else if (amount > balance)
            System.out.println("Insufficient funds");
        else if (balance - amount < 1000)
            System.out.println("Minimum balance required");
        else {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance = " + balance);
        }
        sc.close();
    }
}