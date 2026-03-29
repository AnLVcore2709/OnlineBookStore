package OnlineBookStore.tests;

import OnlineBookStore.MyStack;

public class MyStackTest {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("       SCENARIO: EDITOR UNDO SYSTEM       ");
        System.out.println("==========================================");

        testRecordingActions();
        testPerformingUndo();
        testPeekAction();
        testUndoHistoryEmpty();

        System.out.println("\n==========================================");
        System.out.println("         STACK TESTS COMPLETED            ");
        System.out.println("==========================================");
    }

    // Scenario 1: User performs actions (push)
    public static void testRecordingActions() {
        System.out.println("\n[Scenario 1] User adding courses: 'Java', 'Data Structures', 'Algorithms'...");
        MyStack<String> undoStack = new MyStack<>();
        
        System.out.print("Initial history: ");
        printStack(undoStack);

        undoStack.push("Java Programming");
        undoStack.push("Data Structures");
        undoStack.push("Design Algorithms");

        System.out.print("History after adding courses: ");
        printStack(undoStack);
        System.out.println("Courses in stack: " + undoStack.size());

        if (undoStack.size() == 3) {
            System.out.println("PASS: All 3 courses recorded in stack.");
        } else {
            System.out.println("FAIL: Stack size mismatch.");
        }
    }

    // Scenario 2: User clicks Undo (Removing last added course)
    public static void testPerformingUndo() {
        System.out.println("\n[Scenario 2] Simulation: Removing the most recent course (UNDO)...");
        MyStack<String> undoStack = new MyStack<>();
        undoStack.push("Mathematics");
        undoStack.push("Physics");

        System.out.print("History before removal: ");
        printStack(undoStack);

        String lastAction = undoStack.pop();
        System.out.println("Removed: " + lastAction);

        System.out.print("History after removal: ");
        printStack(undoStack);

        if (lastAction.equals("Physics") && undoStack.size() == 1) {
            System.out.println("PASS: Last course removed correctly (LIFO).");
        } else {
            System.out.println("FAIL: Removal logic error.");
        }
    }

    // Scenario 3: User peeks at current course (peek)
    public static void testPeekAction() {
        System.out.println("\n[Scenario 3] Checking the top of the stack (PEEK)...");
        MyStack<String> undoStack = new MyStack<>();
        undoStack.push("Chemistry");
        undoStack.push("Biology");

        System.out.print("Current Stack: ");
        printStack(undoStack);

        String topAction = undoStack.peek();
        System.out.println("Peeked top course: " + topAction);
        
        if (topAction.equals("Biology") && undoStack.size() == 2) {
            System.out.print("Current Stack after peeking: ");
            printStack(undoStack);
            System.out.println("PASS: Peek correctly returned 'Biology' without removing it.");
        } else {
            System.out.println("FAIL: Peek returned wrong value or modified the stack.");
        }
    }

    // Scenario 4: Undo history management
    public static void testUndoHistoryEmpty() {
        System.out.println("\n[Scenario 4] General stack management (Empty checks)...");
        MyStack<Integer> actions = new MyStack<>();

        System.out.print("Initial actions: ");
        printStack(actions);

        if (actions.isEmpty()) {
            System.out.println("PASS: stack is empty.");
        }

        actions.push(202); // Course Code
        System.out.print("Stack after adding ID: ");
        printStack(actions);

        if (!actions.isEmpty()) {
            System.out.println("PASS: Stack is not empty after push.");
        }

        actions.pop();
        if (actions.isEmpty()) {
            System.out.println("PASS: Stack empty after popping.");
        }

        // Simulating pop on empty stack
        if (actions.pop() == null) {
            System.out.println("PASS: System safely handles pop when stack is empty.");
        } else {
            System.out.println("FAIL: Should return null when empty.");
        }
    }

    private static <T> void printStack(MyStack<T> stack) {
        System.out.print("[");
        for (int i = 0; i < stack.size(); i++) {
            System.out.print(stack.get(i) + (i == stack.size() - 1 ? "" : ", "));
        }
        System.out.println("]");
    }
}
