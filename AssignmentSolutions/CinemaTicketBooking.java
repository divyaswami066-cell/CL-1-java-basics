import java.util.Scanner;

public class CinemaTicketBooking {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Movie type (1-regular, 2-3D, 3-IMAX): ");
        int movie = input.nextInt();
        System.out.print("Seat category (1-standard, 2-premium, 3-recliner): ");
        int seat = input.nextInt();
        System.out.print("Number of tickets: ");
        int tickets = input.nextInt();

        // Assumptions: movie prices Rs. 150/220/300; seat add-ons Rs. 0/100/200.
        // A booking of 5 or more tickets gets 10% off the total.
        double moviePrice;
        switch (movie) {
            case 1:
                moviePrice = 150;
                break;
            case 2:
                moviePrice = 220;
                break;
            case 3:
                moviePrice = 300;
                break;
            default:
                System.out.println("Invalid movie type.");
                input.close();
                return;
        }

        double seatExtra;
        switch (seat) {
            case 1:
                seatExtra = 0;
                break;
            case 2:
                seatExtra = 100;
                break;
            case 3:
                seatExtra = 200;
                break;
            default:
                System.out.println("Invalid seat category.");
                input.close();
                return;
        }

        if (tickets <= 0) {
            System.out.println("Ticket count must be positive.");
        } else {
            double total = (moviePrice + seatExtra) * tickets;
            if (tickets >= 5) {
                total *= 0.90;
            }
            System.out.println("Total ticket cost = Rs. " + total);
        }
        input.close();
    }
}
