package proje;

//this class is a stack. The last order added is removed first.
public class CompletedOrderStack {

    // a node is one element in the stack
    private class Node {
        CompletedOrderRecord orderRecord;
        Node nextNode;

        // creates a node and puts the order information inside it.
        Node(CompletedOrderRecord orderRecord) {
            this.orderRecord = orderRecord;
            this.nextNode = null;
        }

    }
    // the last added node.
    private Node top;

    // adds a new order record to the top of the stack.
    public void push(CompletedOrderRecord orderRecord) {
        Node newNode = new Node(orderRecord);
        newNode.nextNode = top;
        top = newNode;
    }

    // removes and returns the top order record from the stack.
    public CompletedOrderRecord pop() {
        if (top == null) {
            return null;
        }

        //take the top record and remove it.
        CompletedOrderRecord removedOrder = top.orderRecord;
        top = top.nextNode;

        return removedOrder;
    }

    //returns the top order but does not delete it.
    public CompletedOrderRecord peek() {
        if (top == null) {
            return null;
        }

        return top.orderRecord;
    }


    //prints all records, from the top.
    public void printStack() {
        Node current = top;  // start from the top

        // Go through the stack and print each record without removing it.
        while (current != null) {
            System.out.println("order ID: " + current.orderRecord.orderId);
            System.out.println("Customer name: " + current.orderRecord.customerName);
            System.out.println("Completion time: " + current.orderRecord.completionTime);

            current = current.nextNode;  // move to the next node
        }
    }

}
