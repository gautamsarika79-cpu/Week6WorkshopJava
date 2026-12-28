import java.util.ArrayList;

/**
 * Represents a customer in the e-commerce system.
 */
public class Customer {

    private int customerId;
    private String name;
    private String email;
    private String password;

    public Customer(int customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    /**
     * Registers a new customer.
     */
    public void register() {
        System.out.println(name + " registered successfully.");
    }

    /**
     * Checks customer login details.
     */
    public boolean login(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password)) {
            System.out.println("Login successful. Welcome " + name + "!");
            return true;
        }

        System.out.println("Invalid email or password.");
        return false;
    }

    /**
     * Displays available products.
     */
    public void viewProducts(ArrayList<Product> products) {
        System.out.println("Available Products:");

        for (Product product : products) {
            if (product.checkAvailability()) {
                product.getDetails();
                System.out.println("----------------");
            }
        }
    }

    /**
     * Adds a product to the customer's cart.
     */
    public void addToCart(ShoppingCart cart, Product product, int quantity) {
        cart.addProduct(product, quantity);
    }

    /**
     * Completes the checkout process.
     */
    public void checkout(ShoppingCart cart) {
        System.out.println("Checkout completed!");
        cart.viewCartItems();
        System.out.println("Thank you for shopping, " + name + "!");
    }
}
