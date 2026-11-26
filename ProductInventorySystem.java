
import java.util.*;

public class ProductInventorySystem {

    static Scanner sc = new Scanner(System.in);

    // Required Collections
    static HashSet<String> categories = new HashSet<>();
    static TreeSet<String> sortedCategories = new TreeSet<>();
    static LinkedHashSet<String> recentProducts = new LinkedHashSet<>();
    static HashMap<Integer, Integer> inventory = new HashMap<>();

    // Additional collections for product details
    static HashMap<Integer, String> productNames = new HashMap<>();
    static HashMap<Integer, String> productCategories = new HashMap<>();
    static HashMap<Integer, Double> productPrices = new HashMap<>();

    // Add Product
    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (inventory.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (price < 0 || quantity < 0) {
            System.out.println("Price and quantity cannot be negative!");
            return;
        }

        productNames.put(id, name);
        productCategories.put(id, category);
        productPrices.put(id, price);
        inventory.put(id, quantity);

        categories.add(category);
        sortedCategories.add(category);
        recentProducts.add(name);

        System.out.println("Product Added Successfully!");
    }

    // Display All Products
    static void displayProducts() {
        if (inventory.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n---------- PRODUCT INVENTORY ----------");
        System.out.printf("%-10s %-15s %-15s %-12s %-10s%n",
                "ID", "Product", "Category", "Price", "Quantity");

        for (int id : inventory.keySet()) {
            System.out.printf("%-10d %-15s %-15s %-12.2f %-10d%n",
                    id,
                    productNames.get(id),
                    productCategories.get(id),
                    productPrices.get(id),
                    inventory.get(id));
        }

        System.out.println("Total Products: " + inventory.size());
    }

    // Search Product
    static void searchProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.println("Product Name: " + productNames.get(id));
            System.out.println("Category: " + productCategories.get(id));
            System.out.println("Price: " + productPrices.get(id));
            System.out.println("Available Quantity: " + inventory.get(id));
        } else {
            System.out.println("Product Not Found!");
        }
    }

    // Update Quantity
    static void updateQuantity() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.print("Enter New Stock Quantity: ");
        int quantity = sc.nextInt();

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative!");
            return;
        }

        inventory.put(id, inventory.get(id) + quantity);

        System.out.println("Stock Updated Successfully!");
        System.out.println("Available Quantity: " + inventory.get(id));
    }

    // Sell Product
    static void sellProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.print("Enter Quantity Sold: ");
        int sold = sc.nextInt();

        int available = inventory.get(id);

        if (sold <= 0) {
            System.out.println("Enter a valid quantity!");
        } else if (sold > available) {
            System.out.println("Insufficient Stock!");
        } else {
            inventory.put(id, available - sold);

            System.out.println("Sale Completed Successfully!");
            System.out.println("Product: " + productNames.get(id));
            System.out.println("Remaining Quantity: " + inventory.get(id));
        }
    }

    // Remove Product
    static void removeProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        String name = productNames.get(id);
        String category = productCategories.get(id);

        inventory.remove(id);
        productNames.remove(id);
        productCategories.remove(id);
        productPrices.remove(id);
        recentProducts.remove(name);

        // Remove category only if no other product uses it
        boolean categoryUsed = productCategories.containsValue(category);

        if (!categoryUsed) {
            categories.remove(category);
            sortedCategories.remove(category);
        }

        System.out.println("Product Removed Successfully!");
    }

    // Add Category
    static void addCategory() {
        sc.nextLine();

        System.out.print("Enter Category Name: ");
        String category = sc.nextLine();

        if (categories.add(category)) {
            sortedCategories.add(category);
            System.out.println("Category Added Successfully!");
        } else {
            System.out.println("Category Already Exists!");
        }
    }

    // Display Unique Categories
    static void displayCategories() {
        System.out.println("\n--------- PRODUCT CATEGORIES ---------");

        if (categories.isEmpty()) {
            System.out.println("No Categories Available!");
        } else {
            for (String category : categories) {
                System.out.println(category);
            }
        }

        System.out.println("Total Unique Categories: " + categories.size());
    }

    // Sorted Categories
    static void displaySortedCategories() {
        System.out.println("\n--------- SORTED CATEGORIES ----------");

        System.out.println("Ascending Order: " + sortedCategories);

        if (!sortedCategories.isEmpty()) {
            System.out.println("First Category: " + sortedCategories.first());
            System.out.println("Last Category: " + sortedCategories.last());
        }

        System.out.println("Descending Order: " + sortedCategories.descendingSet());
    }

    // Recently Added Products
    static void displayRecentProducts() {
        System.out.println("\n------ RECENTLY ADDED PRODUCTS ------");

        if (recentProducts.isEmpty()) {
            System.out.println("No Products Available!");
        } else {
            for (String name : recentProducts) {
                System.out.println(name);
            }
        }
    }

    // Inventory Report
    static void inventoryReport() {
        if (inventory.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n========== INVENTORY REPORT ==========");

        displayProducts();

        int totalUnits = 0;
        int highestQuantity = -1;
        int highestProductID = -1;

        System.out.println("\nProducts with Quantity Below 5:");

        for (int id : inventory.keySet()) {
            int quantity = inventory.get(id);

            totalUnits += quantity;

            if (quantity < 5) {
                System.out.println(productNames.get(id) + " - " + quantity);
            }

            if (quantity > highestQuantity) {
                highestQuantity = quantity;
                highestProductID = id;
            }
        }

        System.out.println("\nTotal Product Units: " + totalUnits);

        System.out.println("Highest Stock Product: "
                + productNames.get(highestProductID));

        System.out.println("Highest Available Quantity: " + highestQuantity);

        System.out.println("Unique Categories: " + categories);
        System.out.println("Total Categories: " + categories.size());

        System.out.println("=======================================");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("       PRODUCT INVENTORY SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Add Product Category");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Display Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateQuantity();
                    break;

                case 5:
                    sellProduct();
                    break;

                case 6:
                    removeProduct();
                    break;

                case 7:
                    addCategory();
                    break;

                case 8:
                    displayCategories();
                    break;

                case 9:
                    displaySortedCategories();
                    break;

                case 10:
                    displayRecentProducts();
                    break;

                case 11:
                    inventoryReport();
                    break;

                case 12:
                    System.out.println("Thank You for Using Product Inventory System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 12);

        sc.close();
    }
}
