package OnlineBookStore.tests;
import OnlineBookStore.MyQueue;
public class MyQueueTest {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    SCENARIO: CUSTOMER SERVICE QUEUE      ");
        System.out.println("==========================================");

        testCustomerJoining();
        testServingCustomers();
        testQueueEmptyStatus();

        System.out.println("\n==========================================");
        System.out.println("         QUEUE TESTS COMPLETED            ");
        System.out.println("==========================================");
    }

    // Scenario 1: Students join the waitlist (enqueue)
    public static void testCustomerJoining() {
        System.out.println("\n[Scenario 1] Students Alice, Bob, and Charlie joining waitlist...");
        MyQueue<String> waitlist = new MyQueue<>();
        
        System.out.print("Initial waitlist: ");
        printQueue(waitlist);

        waitlist.enqueue("Alice");
        waitlist.enqueue("Bob");
        waitlist.enqueue("Charlie");

        System.out.print("Waitlist after joining: ");
        printQueue(waitlist);
        System.out.println("Students waiting: " + waitlist.size());

        if (waitlist.size() == 3) {
            System.out.println("PASS: All students are successfully in line.");
        } else {
            System.out.println("FAIL: Queue size mismatch.");
        }
    }

    // Scenario 2: Processing students in order (dequeue)
    public static void testServingCustomers() {
        System.out.println("\n[Scenario 2] Processing students (FIFO: First-In-First-Out)...");
        MyQueue<String> waitlist = new MyQueue<>();
        waitlist.enqueue("Alice");
        waitlist.enqueue("Bob");
        waitlist.enqueue("Charlie");

        System.out.print("Current waitlist: ");
        printQueue(waitlist);

        String servingNow = waitlist.dequeue();
        System.out.println("Processing student: " + servingNow);

        System.out.print("Waitlist after processing: ");
        printQueue(waitlist);

        if (servingNow.equals("Alice") && waitlist.size() == 2) {
            System.out.println("PASS: Processed the first student who joined (Alice).");
        } else {
            System.out.println("FAIL: FIFO logic error.");
        }
    }

    // Scenario 3: Monitoring waitlist status
    public static void testQueueEmptyStatus() {
        System.out.println("\n[Scenario 3] Checking if waitlist is empty...");
        MyQueue<Integer> studentIds = new MyQueue<>();

        System.out.print("New session waitlist: ");
        printQueue(studentIds);

        if (studentIds.isEmpty()) {
            System.out.println("PASS: Waitlist is initially empty.");
        }

        studentIds.enqueue(5001);
        System.out.print("Waitlist after student joins: ");
        printQueue(studentIds);

        if (!studentIds.isEmpty()) {
            System.out.println("PASS: Waitlist is active after student joins.");
        }

        studentIds.dequeue();
        if (studentIds.isEmpty()) {
            System.out.println("PASS: Waitlist is clear after processing everyone.");
        }

        // Simulating serving on an empty line
        if (studentIds.dequeue() == null) {
            System.out.println("PASS: System safely handles 'Process' action when waitlist is empty.");
        } else {
            System.out.println("FAIL: Empty queue dequeue should be null.");
        }
    }

    private static <T> void printQueue(MyQueue<T> queue) {
        System.out.print("[");
        for (int i = 0; i < queue.size(); i++) {
            System.out.print(queue.get(i) + (i == queue.size() - 1 ? "" : ", "));
        }
        System.out.println("]");
    }
}
