
class Product1 {
    int productId;
    String name;
    double price;
    int quantity;

    // Parameterized constructor
    Product1(int id, String n, double p, int q) {
        productId = id;
        name = n;
        price = p;
        quantity = q;
    }

    // Calculate total price
    double calculateTotal() {
        return price * quantity;
    }

    // Calculate discount based on quantity
    double calculateDiscount() {
        if (quantity >= 10) {
            return calculateTotal() * 0.20;
        } else if (quantity >= 5) {
            return calculateTotal() * 0.10;
        } else {
            return 0;
        }
    }

    // Calculate final price
    double calculateFinalPrice() {
        return calculateTotal() - calculateDiscount();
    }

    // Display product bill
    void displayBill() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price per Item: Rs. " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: Rs. " + calculateTotal());
        System.out.println("Discount: Rs. " + calculateDiscount());
        System.out.println("Final Amount: Rs. " + calculateFinalPrice());
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        // Create multiple product objects
        Product1 p1 = new Product1(101, "Pen", 10, 12);
        Product1 p2 = new Product1(102, "Notebook", 50, 6);
        Product1 p3 = new Product1(103, "Pencil", 5, 3);

        // Generate individual bills
        p1.displayBill();
        p2.displayBill();
        p3.displayBill();
    }
}
