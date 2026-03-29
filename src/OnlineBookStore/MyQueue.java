package OnlineBookStore;
public class MyQueue<E> {
    private final MyLinkedList<E> list;
    public MyQueue() {
        list = new MyLinkedList<>();
    }
    public void enqueue(E data) {
        list.addLast(data);
    }
    public E dequeue() {
        return list.removeFirst();
    }
    public boolean isEmpty() {
        return list.isEmpty();
    }
    public int size() {
        return list.size();
    }
    public E get(int index) {
        return list.get(index);
    }
}
