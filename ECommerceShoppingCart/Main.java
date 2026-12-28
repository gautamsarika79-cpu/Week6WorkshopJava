import java.util.ArrayList;

/**
 * Demonstrates the E-Commerce Shopping Cart System.
 */
public class Main {

    public static void main(String[] args) {

        // Create customer
        Customer customer = new Customer(
                1, "Sarika", "sarika@gmail.com", "12345");

        customer.register();

        // Customer login
        customer.login("sarika@gmail.com", "12345");

        // Create products
        Product product1 = new Product(101, "Laptop", 85000, 10);
        Product product2 = new Product(102, "Headphones", 2500, 20);
        Product product3 = new Product(103, "Mouse", 1200, 15);

        // Display available products
        ArrayList<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);

        customer.viewProducts(products);

        // Create shopping cart
        ShoppingCart cart = new ShoppingCart();

        // Add products
        customer.addToCart(cart, product1, 1);
        customer.addToCart(cart, product2, 2);

        // View cart
        cart.viewCartItems();

        // Calculate total
        System.out.println("Total Price: Rs. "
                + cart.calculateTotalPrice());

        // Remove product
        cart.removeProduct(102);

        // View updated cart
        cart.viewCartItems();

        // Checkout
        customer.checkout(cart);
    }
}
