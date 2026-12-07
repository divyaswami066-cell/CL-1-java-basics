
class Movie1 {
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    // Parameterized constructor
    Movie1(String name, double price, int seats) {
        movieName = name;
        ticketPrice = price;
        availableSeats = seats;
        bookedSeats = 0;
    }

    // Book tickets
    void bookTickets(int tickets) {
        if (tickets <= 0) {
            System.out.println("Invalid number of tickets");
        } else if (tickets <= availableSeats) {
            bookedSeats = bookedSeats + tickets;
            availableSeats = availableSeats - tickets;

            System.out.println(tickets + " tickets booked successfully");
            System.out.println("Total Amount: Rs. " + (tickets * ticketPrice));
        } else {
            System.out.println("Booking failed! Not enough seats available.");
        }
    }

    // Cancel tickets
    void cancelTickets(int tickets) {
        if (tickets <= 0) {
            System.out.println("Invalid number of tickets");
        } else if (tickets <= bookedSeats) {
            bookedSeats = bookedSeats - tickets;
            availableSeats = availableSeats + tickets;

            System.out.println(tickets + " tickets cancelled successfully");
        } else {
            System.out.println("Cancellation failed! Invalid ticket count.");
        }
    }

    // Display available seats
    void displaySeats() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Ticket Price: Rs. " + ticketPrice);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: " + bookedSeats);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        // Create movie objects
        Movie1 m1 = new Movie1("RRR", 200, 10);
        Movie1 m2 = new Movie1("Pushpa", 150, 5);

        // First movie operations
        m1.displaySeats();
        m1.bookTickets(4);
        m1.displaySeats();

        m1.cancelTickets(2);
        m1.displaySeats();

        m1.bookTickets(20);
        m1.displaySeats();

        // Second movie operations
        m2.displaySeats();
        m2.bookTickets(3);
        m2.displaySeats();
    }
}
