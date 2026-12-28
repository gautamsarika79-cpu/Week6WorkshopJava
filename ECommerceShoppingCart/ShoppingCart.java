import java.util.ArrayList;

/**
 * Manages products added to a customer's shopping cart.
 */
public class ShoppingCart {

    private ArrayList<Product> cartItems;
    private ArrayList<Integer> quantities;
    private double totalPrice;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
        quantities = new ArrayList<>();
        totalPrice = 0;
    }

    /**
     * Adds a product to the shopping cart.
     */
    public void addProduct(Product product, int quantity) {
        if (quantity <= 0 || quantity > product.getStockQuantity()) {
            System.out.println("Invalid quantity or insufficient stock.");
            return;
        }

        cartItems.add(product);
        quantities.add(quantity);
        product.reduceStock(quantity);

        System.out.println(product.getName() + " added to cart.");
    }

    /**
     * Removes a product from the shopping cart and restores stock.
     */
    public void removeProduct(int productId) {
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getProductId() == productId) {

                Product product = cartItems.remove(i);
                int quantity = quantities.remove(i);

                product.increaseStock(quantity);

                System.out.println(product.getName() + " removed from cart.");
                return;
            }
        }

        System.out.println("Product not found in cart.");
    }

    /**
     * Calculates the total price of cart items.
     */
    public double calculateTotalPrice() {
        totalPrice = 0;

        for (int i = 0; i < cartItems.size(); i++) {
            totalPrice += cartItems.get(i).getPrice() * quantities.get(i);
        }

        return totalPrice;
    }

    /**
     * Displays all products in the shopping cart.
     */
    public void viewCartItems() {
        System.out.println("Shopping Cart:");

        for (int i = 0; i < cartItems.size(); i++) {
            System.out.println(
                cartItems.get(i).getName()
                + " x " + quantities.get(i)
                + " = Rs. " + (cartItems.get(i).getPrice() * quantities.get(i))
            );
        }

        System.out.println("Total: Rs. " + calculateTotalPrice());
    }
}
