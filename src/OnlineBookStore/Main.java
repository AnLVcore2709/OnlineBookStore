package OnlineBookStore;
import java.util.Scanner;

public class Main {
    private static final MyQueue<Order> orderQueue = new MyQueue<>();
    private static final MyLinkedList<Order> allOrders = new MyLinkedList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static final MyArrayList<Book> inventory = new MyArrayList<>();
    private static int orderCounter = 1;

    public static void main(String[] args) {
        // Initialize inventory
        inventory.add(new Book("Java Basics", "John Smith", 29.99, 10));
        inventory.add(new Book("Data Structures", "Jane Doe", 39.99, 5));
        inventory.add(new Book("Algorithm Design", "Bob Wilson", 49.99, 3));

        while (true) {
            System.out.println("\n--- MAIN LOGIN ---");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            int role = getIntInput("Choose your role: ");
            if (role == 1) {
                adminMenu();
            } else if (role == 2) {
                customerMenu();
            } else if (role == 3) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println("Invalid role. Try again.");
            }
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Manage Book Inventory (Add/Edit/Delete)");
            System.out.println("2. Process Next Order (FIFO)");
            System.out.println("3. View All Orders");
            System.out.println("4. Search Orders");
            System.out.println("5. Logout");
            int choice = getIntInput("Choose an option: ");
            switch (choice) {
                case 1: manageInventory(); break;
                case 2: processOrder(); break;
                case 3: viewOrders(); break;
                case 4: searchOrder(); break;
                case 5: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void customerMenu() {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Browse & Search Books");
            System.out.println("2. Place Order");
            System.out.println("3. Track Order");
            System.out.println("4. Cancel Order");
            System.out.println("5. Logout");
            int choice = getIntInput("Choose an option: ");
            switch (choice) {
                case 1: browseAndSearchBooks(); break;
                case 2: placeOrder(); break;
                case 3: trackOrder(); break;
                case 4: cancelOrder(); break;
                case 5: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void browseAndSearchBooks() {
        System.out.println("\n--- BROWSE BOOKS ---");
        System.out.printf("%-4s %-25s %-20s %-10s %s%n", "No.", "Title", "Author", "Price", "Stock");
        System.out.println("--------------------------------------------------------------------");
        for (int i = 0; i < inventory.size(); i++) {
            Book b = inventory.get(i);
            System.out.printf("%-4s %-25s %-20s $%-9.2f %d%n",
                    (i + 1) + ".", b.getTitle(), b.getAuthor(), b.getPrice(), b.getQuantity());
        }
        System.out.println("--------------------------------------------------------------------");
        System.out.print("\nSearch by Title/Author (or press Enter to skip): ");
        String query = scanner.nextLine();
        if (!query.isEmpty()) {
            Book found = Algorithms.linearSearchBooks(inventory, query);
            if (found != null) {
                System.out.println("Found: " + found);
            } else {
                System.out.println("No book found matching: " + query);
            }
        }
    }

    private static void manageInventory() {
        System.out.println("\n--- MANAGE INVENTORY ---");
        System.out.println("1. Add New Book");
        System.out.println("2. Edit Existing Book");
        System.out.println("3. Delete Book");
        System.out.println("4. Back");
        int choice = getIntInput("Choose an option: ");
        if (choice == 1) {
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            double price = getDoubleInput("Price: ");
            int quantity = getIntInput("Quantity: ");
            if (Validation.isValidString(title) && Validation.isValidString(author) &&
                    Validation.isValidPrice(price) && Validation.isValidQuantity(quantity)) {
                inventory.add(new Book(title, author, price, quantity));
                System.out.println("Book added successfully.");
            } else {
                Validation.printError("Invalid book details. Title/Author cannot be empty, Price > 0, Quantity >= 0.");
            }
        } else if (choice == 2) {
            System.out.print("Enter Title of book to edit: ");
            String title = scanner.nextLine();
            Book book = Algorithms.linearSearchBooks(inventory, title);
            if (book != null) {
                System.out.print("New Title (leave empty to keep current): ");
                String newTitle = scanner.nextLine();
                if (!newTitle.isEmpty()) book.setTitle(newTitle);

                System.out.print("New Author (leave empty to keep current): ");
                String newAuthor = scanner.nextLine();
                if (!newAuthor.isEmpty()) book.setAuthor(newAuthor);

                System.out.print("New Price (0 to keep current): ");
                double newPrice = getDoubleInput("");
                if (newPrice > 0) book.setPrice(newPrice);

                System.out.print("New Quantity (-1 to keep current): ");
                int newQty = getIntInput("");
                if (newQty >= 0) book.setQuantity(newQty);
                System.out.println("Book updated.");
            } else {
                System.out.println("Book not found.");
            }
        } else if (choice == 3) {
            System.out.print("Enter Title of book to delete: ");
            String title = scanner.nextLine();
            for (int i = 0; i < inventory.size(); i++) {
                if (inventory.get(i).getTitle().equalsIgnoreCase(title)) {
                    inventory.remove(i);
                    System.out.println("Book deleted.");
                    return;
                }
            }
            System.out.println("Book not found.");
        }
    }

    private static void placeOrder() {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine();
        System.out.print("Shipping Address: ");
        String address = scanner.nextLine();
        if (!Validation.isValidString(name) || !Validation.isValidString(address)) {
            Validation.printError("Name and Address cannot be empty.");
            return;
        }
        MyArrayList<Book> booksToOrder = new MyArrayList<>();
        while (true) {
            System.out.println("\n--- AVAILABLE BOOKS ---");
            System.out.printf("%-4s %-25s %-20s %-10s %s%n", "No.", "Title", "Author", "Price", "Stock");
            System.out.println("--------------------------------------------------------------------");
            for (int i = 0; i < inventory.size(); i++) {
                Book b = inventory.get(i);
                System.out.printf("%-4s %-25s %-20s %-10s %s%n",
                        (i + 1) + ".", b.getTitle(), b.getAuthor(), b.getPrice(), b.getQuantity());
            }
            System.out.println("--------------------------------------------------------------------");
            int bookChoice = getIntInput("Choose a book by number (or 0 to finish): ");
            if (bookChoice == 0) break;
            if (bookChoice < 1 || bookChoice > inventory.size()) {
                System.out.println("Invalid choice.");
                continue;
            }
            Book selected = inventory.get(bookChoice - 1);
            int qty = getIntInput("Quantity to order: ");
            if (qty > selected.getQuantity()) {
                System.out.println("Not enough stock! Available: " + selected.getQuantity());
            } else {
                selected.setQuantity(selected.getQuantity() - qty);
                booksToOrder.add(new Book(selected.getTitle(), selected.getAuthor(), selected.getPrice(), qty));
                System.out.println("Added to order.");
            }
        }
        if (booksToOrder.size() > 0) {
            System.out.println("Sorting books by Title...");
            Algorithms.mergeSort(booksToOrder, "title");
            Order order = new Order("ORD" + (orderCounter++), name, address, booksToOrder);
            orderQueue.enqueue(order);
            allOrders.addLast(order);
            System.out.println("Order placed successfully! ID: " + order.getOrderId());
        } else {
            System.out.println("Order cancelled (no books).");
        }
    }

    private static void trackOrder() {
        if (allOrders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.println("\n--- ALL ORDERS ---");
        for (int i = 0; i < allOrders.size(); i++) {
            System.out.println(allOrders.get(i));
            System.out.println("-----------------");
        }
    }

    private static void cancelOrder() {
        System.out.print("Enter Order ID to cancel: ");
        String id = scanner.nextLine();
        Order order = Algorithms.linearSearchOrders(allOrders, id);
        if (order != null) {
            if (order.getStatus().equalsIgnoreCase("Pending")) {
                order.setStatus("Cancelled");
                System.out.println("Order cancelled successfully.");
            } else {
                System.out.println("Cannot cancel order with status: " + order.getStatus());
            }
        } else {
            System.out.println("Order not found.");
        }
    }

    private static void processOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("No orders to process.");
            return;
        }
        Order order = orderQueue.dequeue();
        order.setStatus("Processing");
        System.out.println("Processing order: " + order.getOrderId());
        System.out.print("Mark order as Completed? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            order.setStatus("Completed");
            System.out.println("Order COMPLETED.");
        } else {
            System.out.println("Order is still PROCESSING.");
        }
    }

    private static void viewOrders() {
        if (allOrders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.println("\n--- ALL ORDERS ---");
        for (int i = 0; i < allOrders.size(); i++) {
            System.out.println(allOrders.get(i));
            System.out.println("-----------------");
        }
    }

    private static void searchOrder() {
        System.out.print("Enter Order ID or Customer Name: ");
        String query = scanner.nextLine();
        Order result = Algorithms.linearSearchOrders(allOrders, query);
        if (result != null) {
            System.out.println("\nOrder Found:");
            System.out.println(result);
        } else {
            System.out.println("Order not found.");
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a decimal.");
            }
        }
    }
}