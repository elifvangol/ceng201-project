package proje;

public class FoodQueue {

    class Node {
        FoodRequest request;
        Node nextNode;

        Node(FoodRequest request) {
            this.request = request;
            this.nextNode = null;
        }
    }

    Node front;
    Node rear;
    int count;

    public void enqueue(FoodRequest request) {

        Node newNode = new Node(request);

        // If the queue is empty the new node becomes both the first and the last one
        if (rear == null) {
            rear = newNode;
            front = newNode;
        } else {
            rear.nextNode = newNode;
            rear = newNode;
        }
        count++;
    }

    public FoodRequest dequeue() {
        // If the queue is empty return null
        if (front == null) {
            return null;
        }
        // Keep the oldest request and move front to the next node
        FoodRequest removeRequest = front.request;
        front = front.nextNode;

        //if the queue is empty so there is no last node either
        if (front == null) {
            rear = null;
        }
        count--;

        return removeRequest;
        }

     //returns the number of requests currently in the queue
    public int size() {
        return count;
    }
    public void printQueue() {

        //start from the first node
        Node current = front;

        //visit each node until we reach the end of the queue
        while (current != null) {
            System.out.println("Order ID: " + current.request.orderId);
            System.out.println("Food Request Count: " + current.request.foodRequestCount);

            //move to the next node
            current = current.nextNode;
        }
    }
}

