import java.util.*;

class CartItem {
    private final String productId;
    private final String name;
    private final double unitPrice;
    private int quantity;

    public CartItem(String name, double unitPrice, int quantity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        this.productId = UUID.randomUUID().toString();
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    public void increment() {
        quantity++;
    }

    public boolean decrement() {
        if (quantity <= 1) {
            return false;
        }
        quantity--;
        return true;
    }

    public double totalPrice() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("%s | Unit Price: %.2f | Qty: %d | Total: %.2f",
                name, unitPrice, quantity, totalPrice());
    }
}

public class E_CommerceShoppingCartManager {

    private final Scanner scanner = new Scanner(System.in);
    private final Map<Integer, CartItem> catalog = new LinkedHashMap<>();
    private final List<CartItem> cart = new ArrayList<>();

    public static void main(String[] args) {
        E_CommerceShoppingCartManager app = new E_CommerceShoppingCartManager();
        app.start();
    }

    public E_CommerceShoppingCartManager() {
        catalog.put(1, new CartItem("Egg", 10.0, 0));
        catalog.put(2, new CartItem("Milk", 20.0, 0));
        catalog.put(3, new CartItem("Noodles", 30.0, 0));
    }

    private void start() {
        System.out.println("\n==============================");
        System.out.println("   E-COMMERCE CART MANAGER   ");
        System.out.println("==============================");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                case "2":
                case "3":
                    addToCart(Integer.parseInt(choice));
                    break;
                case "4":
                    printCart();
                    break;
                case "5":
                    incrementQuantity();
                    break;
                case "6":
                    decrementQuantity();
                    break;
                case "7":
                    printTotalBill();
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n------------------------------");
        System.out.println("        PRODUCT CATALOG       ");
        System.out.println("------------------------------");
        for (Map.Entry<Integer, CartItem> entry : catalog.entrySet()) {
            CartItem item = entry.getValue();
            System.out.printf("%d) %-10s | Price: %.2f%n",
                    entry.getKey(), item.getName(), item.getUnitPrice());
        }

        System.out.println("\n------------------------------");
        System.out.println("           ACTIONS            ");
        System.out.println("------------------------------");
        System.out.println("1 - Add Egg");
        System.out.println("2 - Add Milk");
        System.out.println("3 - Add Noodles");
        System.out.println("4 - View Cart");
        System.out.println("5 - Increment Quantity (+)");
        System.out.println("6 - Decrement Quantity (-)");
        System.out.println("7 - View Total Payable Amount");
        System.out.println("0 - Exit");
        System.out.println("------------------------------");
    }

    private void addToCart(int option) {
        CartItem product = catalog.get(option);
        if (product == null) {
            System.out.println("Invalid product.");
            return;
        }

        CartItem existing = findByProductId(product.getProductId());
        if (existing != null) {
            existing.increment();
            System.out.printf("Increased quantity of %s to %d.%n",
                    existing.getName(), existing.getQuantity());
        } else {
            CartItem newItem = new CartItem(
                    product.getName(), product.getUnitPrice(), 1);
            try {
                java.lang.reflect.Field idField = CartItem.class.getDeclaredField("productId");
                idField.setAccessible(true);
                idField.set(newItem, product.getProductId());
            } catch (Exception ignored) {}

            cart.add(newItem);
            System.out.printf("Added %s to cart (qty 1).%n", newItem.getName());
        }
    }

    private CartItem findByProductId(String productId) {
        for (CartItem item : cart) {
            if (item.getProductId().equals(productId)) return item;
        }
        return null;
    }

    private void printCart() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty.");
            return;
        }
        System.out.println("\n------------------------------");
        System.out.println("         YOUR CART            ");
        System.out.println("------------------------------");
        int i = 1;
        for (CartItem item : cart) {
            System.out.printf("%d) %s%n", i++, item);
        }
    }

    private void incrementQuantity() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        printCart();
        System.out.print("Enter item number to increment: ");
        try {
            int index = Integer.parseInt(scanner.nextLine());
            if (index < 1 || index > cart.size()) {
                System.out.println("Invalid index.");
                return;
            }
            CartItem item = cart.get(index - 1);
            item.increment();
            System.out.printf("Incremented %s to %d.%n",
                    item.getName(), item.getQuantity());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private void decrementQuantity() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        printCart();
        System.out.print("Enter item number to decrement: ");
        try {
            int index = Integer.parseInt(scanner.nextLine());
            if (index < 1 || index > cart.size()) {
                System.out.println("Invalid index.");
                return;
            }
            CartItem item = cart.get(index - 1);
            if (!item.decrement()) {
                System.out.println("Quantity cannot be less than 1.");
            } else {
                System.out.printf("Decremented %s to %d.%n",
                        item.getName(), item.getQuantity());
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private void printTotalBill() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty. Nothing to bill.");
            return;
        }

        System.out.println("\n====================================");
        System.out.println("             BILL SUMMARY            ");
        System.out.println("====================================");
        System.out.printf("%-12s %-10s %-10s %-10s%n", "Item", "Unit", "Qty", "Subtotal");
        System.out.println("------------------------------------");

        double total = 0;
        for (CartItem item : cart) {
            System.out.printf("%-12s %-10.2f %-10d %-10.2f%n",
                    item.getName(), item.getUnitPrice(), item.getQuantity(), item.totalPrice());
            total += item.totalPrice();
        }

        System.out.println("------------------------------------");
        System.out.printf("%-30s : %.2f%n", "TOTAL PAYABLE AMOUNT", total);
        System.out.println("====================================\n");
    }
}