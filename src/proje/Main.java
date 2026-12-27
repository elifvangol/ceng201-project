package proje;

public class Main {
    public static void main(String[] args) {

        System.out.println("TASK 1:ORDER LIST");

        OrderList list = new OrderList();

        Order order1 = new Order(1, "Elif", 1, 1, 1000);
        Order order2 = new Order(2, "Sıla", 2, 2, 1100);
        Order order3 = new Order(3, "Kağan", 3, 3, 1200);
        Order order4 = new Order(4, "Zeynep", 4, 4, 1300);
        Order order5 = new Order(5, "Naz", 5, 5, 1400);

        list.addOrder(order1);
        list.addOrder(order2);
        list.addOrder(order3);
        list.addOrder(order4);
        list.addOrder(order5);

        list.removeOrder(3);

        Order foundOrder = list.findOrder(2);

        if (foundOrder != null) {
            System.out.println("Found order: " + foundOrder.customerName);
        } else {
            System.out.println("Order not found");
        }

        list.printList();

        System.out.println("\nTASK 2:FOOD PREPARATION QUEUE");

        //create an empty queue for food request
        FoodQueue queue = new FoodQueue();

        //create sample requests
        FoodRequest request1 = new FoodRequest(1, 1, 1000);
        FoodRequest request2 = new FoodRequest(2, 2, 1100);
        FoodRequest request3 = new FoodRequest(3, 3, 1200);
        FoodRequest request4 = new FoodRequest(4, 4, 1300);
        FoodRequest request5 = new FoodRequest(5, 5, 1400);
        FoodRequest request6 = new FoodRequest(6, 6, 1500);
        FoodRequest request7 = new FoodRequest(7, 7, 1600);
        FoodRequest request8 = new FoodRequest(8, 8, 1700);

        //add all requests to the queue in the order
        queue.enqueue(request1);
        queue.enqueue(request2);
        queue.enqueue(request3);
        queue.enqueue(request4);
        queue.enqueue(request5);
        queue.enqueue(request6);
        queue.enqueue(request7);
        queue.enqueue(request8);

        //remove three oldest requests
        //FIFO
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();

        //print the requests that are still waiting
        System.out.println("Remaining food requests:");
        queue.printQueue();

        //print how many request are left
        System.out.println("Queue size: " + queue.size());

        System.out.println("\nTASK 3:COMPLETED ORDER STACK");


        //create a stack and add 5 completed order records.
        CompletedOrderStack stack = new CompletedOrderStack();
        stack.push(new CompletedOrderRecord(1, "Elif", 1000));
        stack.push(new CompletedOrderRecord(2, "Sıla", 1100));
        stack.push(new CompletedOrderRecord(3, "Kağan", 1200));
        stack.push(new CompletedOrderRecord(4, "Zeynep", 1300));
        stack.push(new CompletedOrderRecord(5, "Naz", 1400));

         //remove the 2 most recent records.
        stack.pop();
        stack.pop();

        //print the remaining records.
        System.out.println("Remaining completed orders:");
        stack.printStack();


        System.out.println("TASK 4: RESTAURANT SYSTEM");
        RestaurantSystem restaurant = new RestaurantSystem();

        //add 10 orders
        restaurant.addOrder(new Order(1, "Elif", 1, 2, 1500));
        restaurant.addOrder(new Order(2, "Sıla", 2, 3, 1200));
        restaurant.addOrder(new Order(3, "Ahmet", 3, 1, 1900));
        restaurant.addOrder(new Order(4, "Kağan", 4, 4, 1000));
        restaurant.addOrder(new Order(5, "Zeynep", 5, 2, 1700));
        restaurant.addOrder(new Order(6, "Naz", 6, 3, 1100));
        restaurant.addOrder(new Order(7, "Gökçe", 7, 1, 1800));
        restaurant.addOrder(new Order(8, "Ebrar", 8, 2, 1300));
        restaurant.addOrder(new Order(9, "Mert", 9, 5, 1600));
        restaurant.addOrder(new Order(10, "Selin", 10, 2, 1400));

        //add 5 food requests
        restaurant.addFoodRequest(new FoodRequest(1, 2, 1500));
        restaurant.addFoodRequest(new FoodRequest(2, 3, 1510));
        restaurant.addFoodRequest(new FoodRequest(3, 1, 1520));
        restaurant.addFoodRequest(new FoodRequest(4, 4, 1530));
        restaurant.addFoodRequest(new FoodRequest(5, 2, 1540));

        //add 2 completed order records
        restaurant.addCompletedOrder(new CompletedOrderRecord(11, "Burak", 2000));
        restaurant.addCompletedOrder(new CompletedOrderRecord(12, "Derya", 2100));

        //process 4 food requests
        for (int i = 0; i < 4; i++) {
            restaurant.processFoodRequest();
        }

        //print the final state and sort the orders by waiting time.
        restaurant.printSystemState();
        restaurant.sortOrdersByWaitingTime();

   }

}
