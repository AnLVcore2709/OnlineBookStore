package OnlineBookStore.tests;

import OnlineBookStore.MyLinkedList;

public class MyLinkedListTest {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   SCENARIO: BROWSER HISTORY MANAGEMENT   ");
        System.out.println("==========================================");

        testVisitingPages();
        testNavigatingBack();
        testClearingSpecificHistory();
        testHistoryStatus();

        System.out.println("\n==========================================");
        System.out.println("       COLLECTION TESTS COMPLETED         ");
        System.out.println("==========================================");
    }

    // Scenario 1: Visiting new pages (addLast)
    public static void testVisitingPages() {
        System.out.println("\n[Scenario 1] Visiting new websites...");
        MyLinkedList<String> history = new MyLinkedList<>();
        
        System.out.print("Initial history: ");
        printList(history);

        history.addLast("google.com");
        history.addLast("github.com");
        history.addFirst("stackoverflow.com");

        System.out.print("History after visiting pages: ");
        printList(history);
        System.out.println("Pages visited: " + history.size());
        System.out.println("Page visited: " + history.get(2));
    }

    // Scenario 2: Navigating back (removeFirst is like removing oldest) 
    public static void testNavigatingBack() {
        System.out.println("\n[Scenario 2] Simulation: Oldest history cleanup...");
        MyLinkedList<String> history = new MyLinkedList<>();
        history.addLast("old-page.com");
        history.addLast("new-page.com");

        System.out.print("Current history: ");
        printList(history);

        String oldest = history.removeFirst();
        System.out.println("Removing oldest entry: " + oldest);

        System.out.print("History after cleanup: ");
        printList(history);

        if (oldest.equals("old-page.com") && history.size() == 1) {
            System.out.println("PASS: Oldest entry removed correctly.");
        } else {
            System.out.println("FAIL: Oldest entry removal failed.");
        }

        // Test remove on empty history
        history.removeFirst(); // removes new-page.com
        if (history.removeFirst() == null) {
            System.out.println("PASS: System handles empty history cleanup.");
        } else {
            System.out.println("FAIL: Should return null when empty.");
        }
    }

    // Scenario 3: Checking current page (peekFirst if we add to front)
    public static void testClearingSpecificHistory() {
        System.out.println("\n[Scenario 3] Checking current page (Top of history)...");
        MyLinkedList<String> history = new MyLinkedList<>();
        history.addFirst("google.com");
        history.addFirst("previous-page.com");

        System.out.print("History (latest first): ");
        printList(history);

        String current = history.peekFirst();
        System.out.println("Viewing current page (at the top): " + current);

        if (current.equals("previous-page.com") && history.size() == 2) {
            System.out.println("PASS: peekFirst returned the most recently added page.");
        } else {
            System.out.println("FAIL: peekFirst failed.");
        }
    }

    // Scenario 4: General history status
    public static void testHistoryStatus() {
        System.out.println("\n[Scenario 4] Checking if history is empty...");
        MyLinkedList<String> history = new MyLinkedList<>();

        System.out.print("New session history: ");
        printList(history);

        if (history.isEmpty()) {
            System.out.println("PASS: New history is empty.");
        }

        history.addLast("some-site.com");
        System.out.print("History after visit: ");
        printList(history);

        if (!history.isEmpty()) {
            System.out.println("PASS: History reflects active session.");
        } else {
            System.out.println("FAIL: Size updates failed.");
        }
    }

    private static <T> void printList(MyLinkedList<T> list) {
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i == list.size() - 1 ? "" : ", "));
        }
        System.out.println("]");
    }
}