package OnlineBookStore.tests;

import OnlineBookStore.MyArrayList;

public class MyArrayListTest {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   SCENARIO: INVENTORY MANAGEMENT SYSTEM  ");
        System.out.println("==========================================");

        testInventoryInitialization();
        testProductLookup();
        testProductDiscontinuation();
        testWarehouseExpansion();

        System.out.println("\n==========================================");
        System.out.println("       COLLECTION TESTS COMPLETED         ");
        System.out.println("==========================================");
    }

    // Scenario 1: Initializing inventory with new products
    public static void testInventoryInitialization() {
        System.out.println("\n[Scenario 1] Adding new products to inventory...");
        MyArrayList<Integer> inventory = new MyArrayList<>();
        
        System.out.print("Initial inventory: ");
        printList(inventory);

        inventory.add(1001); // Product A
        inventory.add(1002); // Product B
        inventory.add(1003); // Product C
        
        System.out.print("Inventory after additions: ");
        printList(inventory);
        System.out.println("Total products in stock: " + inventory.size());
        
        if (inventory.size() == 3) {
            System.out.println("PASS: Inventory correctly initialized with 3 products.");
        } else {
            System.out.println("FAIL: Inventory size mismatch.");
        }
    }

    // Scenario 2: Looking up a product ID by index
    public static void testProductLookup() {
        System.out.println("\n[Scenario 2] Looking up product at shelf index 1...");
        MyArrayList<Integer> inventory = new MyArrayList<>();
        inventory.add(1001);
        inventory.add(1002);

        System.out.print("Current inventory: ");
        printList(inventory);

        int productId = inventory.get(1);
        System.out.println("Found Product ID at index 1: " + productId);

        if (productId == 1002) {
            System.out.println("PASS: Correct product ID retrieved.");
        } else {
            System.out.println("FAIL: Wrong product ID retrieved.");
        }

        // Simulating invalid access
        try {
            System.out.println("Attempting to access empty shelf 5...");
            inventory.get(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASS: System correctly prevented access to empty shelf.");
        }
    }

    // Scenario 3: Removing a discontinued product
    public static void testProductDiscontinuation() {
        System.out.println("\n[Scenario 3] Discountinuing product 1002 (at index 1)...");
        MyArrayList<Integer> inventory = new MyArrayList<>();
        inventory.add(1001);
        inventory.add(1002);
        inventory.add(1003);

        System.out.print("Inventory before removal: ");
        printList(inventory);

        inventory.remove(1); // Remove 1002
        System.out.print("Inventory after removal: ");
        printList(inventory);
        System.out.println("New inventory size: " + inventory.size());

        if (inventory.size() == 2 && inventory.get(1) == 1003) {
            System.out.println("PASS: Product removed and list shifted correctly.");
        } else {
            System.out.println("FAIL: Removal logic failed.");
        }
    }

    // Scenario 4: Warehouse expansion (Resizing)
    public static void testWarehouseExpansion() {
        System.out.println("\n[Scenario 4] Adding mass shipment (Warehouse Expansion)...");
        MyArrayList<Integer> inventory = new MyArrayList<>();
        
        System.out.println("Adding 12 items beyond default capacity (5)...");
        // Simulating filling up beyond default capacity
        for (int i = 0; i < 12; i++) {
            inventory.add(2000 + i);
        }

        System.out.print("Full inventory: ");
        printList(inventory);
        System.out.println("Final inventory size: " + inventory.size());
        
        if (inventory.size() == 12 && inventory.get(11) == 2011) {
            System.out.println("PASS: Warehouse expanded automatically to accommodate new shipment.");
        } else {
            System.out.println("FAIL: Expansion failed.");
        }
    }

    private static <T> void printList(MyArrayList<T> list) {
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i == list.size() - 1 ? "" : ", "));
        }
        System.out.println("]");
    }
}