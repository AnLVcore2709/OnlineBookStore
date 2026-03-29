package OnlineBookStore;

public class MyStack<E> {
    private final MyLinkedList<E> list;

    public MyStack() {
        list = new MyLinkedList<>();
    }
    public void push(E data) {
        list.addFirst(data);
    }
    public E pop() {
        return list.removeFirst();
    }
    public boolean isEmpty() {
        return list.isEmpty();
    }
    public int size() {
        return list.size();
    }
    public E peek() {
        return list.peekFirst();
    }
    public E get(int index) {
        return list.get(index);
    }
}
