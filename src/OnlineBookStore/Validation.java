package OnlineBookStore;
public class Validation {
    // Validate that a string is not null or empty
    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    // Validate that a price is positive
    public static boolean isValidPrice(double price) {
        return price > 0;
    }

    // Validate that a quantity is non-negative
    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }

    // Validate if an order ID format is correct (e.g., starts with ORD)
    public static boolean isValidOrderId(String orderId) {
        return orderId != null && orderId.startsWith("ORD");
    }

    // Helper to print error messages (can be expanded later)
    public static void printError(String message) {
        System.out.println("VALIDATION ERROR: " + message);
    }
}
