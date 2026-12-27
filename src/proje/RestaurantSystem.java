package proje;

public class RestaurantSystem {

    private OrderList orders = new OrderList();
    private FoodQueue foodRequest = new FoodQueue();
    private CompletedOrderStack orderRecords = new CompletedOrderStack();

    //add a new order to the active order list
    public void addOrder(Order order) {
         orders.addOrder(order);
    }

    //add a food request to the end ofg the queue.
    public void addFoodRequest(FoodRequest request) {
        foodRequest.enqueue(request);
    }

    //add a completed order to the stack.
    public void addCompletedOrder(CompletedOrderRecord record) {
        orderRecords.push(record);
    }

    //removes the oldest request and processes it.
    public void processFoodRequest() {
        FoodRequest request = foodRequest.dequeue();

        if (request == null) {
            System.out.println("No food requests available to process.");
        } else {
            System.out.println("Processed food request for order ID: " + request.orderId);
        }
    }

    //print the active orders
    public void printSystemState() {
        System.out.println("Active orders: ");
        orders.printList();

        System.out.println("Food queue: ");
        foodRequest.printQueue();

        System.out.println("Completed orders: ");
        orderRecords.printStack();
    }
    // Sorts the current orders and prints them.
    public void sortOrdersByWaitingTime() {
        orders.sortByWaitingTime();
        System.out.println("Orders sorted by waiting time");
        orders.printList();
    }
}