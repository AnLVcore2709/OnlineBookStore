package OnlineBookStore;
public class Algorithms {
    public static <T extends Comparable<T>> void mergeSort(MyArrayList<T> list) {
        if (list.size() <= 1) return;
        @SuppressWarnings("unchecked")
        T[] array = (T[]) new Comparable[list.size()];
        for (int i = 0; i < list.size(); i++) array[i] = list.get(i);
        sortGeneric(array, 0, array.length - 1);
        while (list.size() > 0) list.remove(0);
        for (T item : array) list.add(item);
    }

    private static <T extends Comparable<T>> void sortGeneric(T[] array, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            sortGeneric(array, left, mid);
            sortGeneric(array, mid + 1, right);
            mergeGeneric(array, left, mid, right);
        }
    }

    private static <T extends Comparable<T>> void mergeGeneric(T[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        @SuppressWarnings("unchecked")
        T[] L = (T[]) new Comparable[n1];
        @SuppressWarnings("unchecked")
        T[] R = (T[]) new Comparable[n2];
        for (int i = 0; i < n1; ++i) L[i] = array[left + i];
        for (int j = 0; j < n2; ++j) R[j] = array[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].compareTo(R[j]) <= 0) array[k++] = L[i++];
            else array[k++] = R[j++];
        }
        while (i < n1) array[k++] = L[i++];
        while (j < n2) array[k++] = R[j++];
    }

    // Merge Sort for MyArrayList of Books
    public static void mergeSort(MyArrayList<Book> list, String criteria) {
        if (list.size() <= 1) return;
        Book[] array = new Book[list.size()];
        for (int i = 0; i < list.size(); i++) {
            array[i] = list.get(i);
        }
        sort(array, 0, array.length - 1, criteria);
        // Put back into MyArrayList
        while (list.size() > 0) {
            list.remove(0); // clear correctly
        }
        for (Book b : array) {
            list.add(b);
        }
    }

    private static void sort(Book[] array, int left, int right, String criteria) {
        if (left < right) {
            int mid = (left + right) / 2;
            sort(array, left, mid, criteria);
            sort(array, mid + 1, right, criteria);
            merge(array, left, mid, right, criteria);
        }
    }

    private static void merge(Book[] array, int left, int mid, int right, String criteria) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Book[] L = new Book[n1];
        Book[] R = new Book[n2];
        for (int i = 0; i < n1; ++i) L[i] = array[left + i];
        for (int j = 0; j < n2; ++j) R[j] = array[mid + 1 + j];
        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            boolean compare;
            if (criteria.equalsIgnoreCase("title")) {
                compare = L[i].getTitle().compareToIgnoreCase(R[j].getTitle()) <= 0;
            } else {
                compare = L[i].getAuthor().compareToIgnoreCase(R[j].getAuthor()) <= 0;
            }
            if (compare) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
        }
    }

    public static <T> int linearSearch(MyArrayList<T> list, T query) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(query)) return i;
        }
        return -1;
    }

    // Linear Search for Order in a MyLinkedList
    public static Order linearSearchOrders(MyLinkedList<Order> orders, String query) {
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            if (order.getOrderId().equalsIgnoreCase(query) || order.getCustomerName().equalsIgnoreCase(query)) {
                return order;
            }
        }
        return null;
    }

    // Linear Search for Books in a MyArrayList
    public static Book linearSearchBooks(MyArrayList<Book> inventory, String query) {
        for (int i = 0; i < inventory.size(); i++) {
            Book book = inventory.get(i);
            if (book.getTitle().equalsIgnoreCase(query) || book.getAuthor().equalsIgnoreCase(query)) {
                return book;
            }
        }
        return null;
    }
}