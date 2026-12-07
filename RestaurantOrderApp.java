import java.util.ArrayList;

class MenuItem {
    private String name;
    private double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class Customer {
    private String name;

    Customer(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

class Order {
    private Customer customer;
    private ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        items.add(item);
    }

    double calculateTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    double calculateDiscount() {
        return calculateTotal() >= 1000 ? calculateTotal() * 0.10 : 0;
    }

    void display() {
        System.out.println("Customer: " + customer.getName());
        System.out.println("Ordered Items:");
        for (MenuItem item : items) {
            System.out.println(item.getName() + " - Rs." + item.getPrice());
        }
        System.out.println("Total: Rs." + calculateTotal());
        System.out.println("Discount: Rs." + calculateDiscount());
        System.out.println("Final Bill: Rs." +
                (calculateTotal() - calculateDiscount()));
    }
}

class Restaurant {
    private ArrayList<MenuItem> menu = new ArrayList<>();

    void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    void displayMenu() {
        System.out.println("--- Restaurant Menu ---");
        for (MenuItem item : menu) {
            System.out.println(item.getName() + " - Rs." + item.getPrice());
        }
    }
}

public class RestaurantOrderApp {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        MenuItem pizza = new MenuItem("Pizza", 600);
        MenuItem burger = new MenuItem("Burger", 250);
        MenuItem juice = new MenuItem("Juice", 200);

        restaurant.addMenuItem(pizza);
        restaurant.addMenuItem(burger);
        restaurant.addMenuItem(juice);
        restaurant.displayMenu();

        Customer customer = new Customer("Divya");
        Order order = new Order(customer);

        order.addItem(pizza);
        order.addItem(burger);
        order.addItem(juice);

        System.out.println("\n--- Order Bill ---");
        order.display();
    }
}