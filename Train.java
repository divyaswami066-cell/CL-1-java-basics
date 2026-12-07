import java.util.Scanner;

public class Train{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Age: ");
        int age = sc.nextInt();

        System.out.print("Distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Class (1-General, 2-Sleeper, 3-AC): ");
        int type = sc.nextInt();

        double rate = 0;

        switch (type) {
            case 1: rate = 1; break;
            case 2: rate = 2; break;
            case 3: rate = 4; break;
            default:
                System.out.println("Invalid class");
                sc.close();
                return;
        }

        double fare = distance * rate;

        if (age < 5)
            fare = 0;
        else if (age >= 60)
            fare = fare * 0.90;

        System.out.println("Ticket fare = " + fare);
        sc.close();
    }
}