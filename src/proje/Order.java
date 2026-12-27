package proje;

public class Order {
    int orderId;
    String customerName;
    int tableNumber;
    int itemCount;
    long orderTime;

    public Order(int id, String customer, int table, int totalItems, long orderTime) {

        this.orderId = id;
        this.customerName = customer;
        this.tableNumber = table;
        this.itemCount = totalItems;
        this.orderTime = orderTime;
    }
}
