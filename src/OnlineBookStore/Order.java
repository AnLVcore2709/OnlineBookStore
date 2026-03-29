package OnlineBookStore;

public class Order {
    private final String orderId;
    private final String customerName;
    private final String address;
    private final MyArrayList<Book> books;
    private String status;

    public Order(String orderId, String customerName, String address, MyArrayList<Book> books) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.address = address;
        this.books = books;
        this.status = "Pending";
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getAddress() { return address; }
    public MyArrayList<Book> getBooks() { return books; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(orderId).append("\n");
        sb.append("Customer: ").append(customerName).append("\n");
        sb.append("Address: ").append(address).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("Books:\n");
        for (int i = 0; i < books.size(); i++) {
            sb.append("  - ").append(books.get(i)).append("\n");
        }
        return sb.toString();
    }
}
