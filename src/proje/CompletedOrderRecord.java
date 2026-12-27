package proje;

public class CompletedOrderRecord {
    int orderId;
    String customerName;
    long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

}
