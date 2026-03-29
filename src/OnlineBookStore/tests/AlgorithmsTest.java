package OnlineBookStore.tests;
import OnlineBookStore.Algorithms;
import OnlineBookStore.MyArrayList;
public class AlgorithmsTest {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     SCENARIO: LEADERBOARD ALGORITHMS     ");
        System.out.println("==========================================");
        testScoreSorting();
        testPlayerSearch();
        System.out.println("\n==========================================");
        System.out.println("       ALGORITHMS TESTS COMPLETED         ");
        System.out.println("==========================================");
    }

    // Scenario 1: Sorting scores (Merge Sort)
    public static void testScoreSorting() {
        System.out.println("\n[Scenario 1] Sorting game scores (Descending order)...");
        MyArrayList<Integer> scores = new MyArrayList<>();
        scores.add(450);
        scores.add(990);
        scores.add(120);
        scores.add(780);
        System.out.print("Original list: ");
        printList(scores);
        Algorithms.mergeSort(scores); // Calls the static method from Algorithms class
        System.out.print("Sorted list: ");
        printList(scores);
        if (scores.get(0) == 120 && scores.get(3) == 990) {
            System.out.println("PASS: Scores sorted successfully.");
        } else {
            System.out.println("FAIL: Sorting logic error.");
        }
    }

    // Scenario 2: Searching for a specific player (Linear Search)
    public static void testPlayerSearch() {
        System.out.println("\n[Scenario 2] Locating player 'Bob' in the list...");
        MyArrayList<String> players = new MyArrayList<>();
        players.add("Alice");
        players.add("Bob");
        players.add("Charlie");
        System.out.print("Player list: ");
        printList(players);
        int index = Algorithms.linearSearch(players, "Bob"); // Calls the static method from Algorithms class
        System.out.println("Bob found at index: " + index);
        if (index == 1) {
            System.out.println("PASS: Player located correctly.");
        } else {
            System.out.println("FAIL: Searching failed.");
        }
        // Searching non-existent player
        int missingIndex = Algorithms.linearSearch(players, "Dave");
        if (missingIndex == -1) {
            System.out.println("PASS: System correctly reported 'not found' for Dave.");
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
