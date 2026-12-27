package proje;

public class FoodRequest {

    int orderId;
    int foodRequestCount;
    long requestTime;

    public FoodRequest(int orderId, int foodRequestCount, long requestTime) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }
}