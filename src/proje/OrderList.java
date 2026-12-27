package proje;

public class OrderList {

    class Node {
        Order order;
        Node nextNode;

        Node(Order order) {
            this.order = order;
            this.nextNode = null;
        }
    }

    Node headNode;

    public void addOrder(Order order) {

        Node newNode =new Node(order);

        if (headNode == null) {
            headNode = newNode;
            return;
        }

        Node current = headNode;

        while (current.nextNode !=null) {
            current = current.nextNode;
        }

        current.nextNode = newNode;
    }

    // remove an order using ID
    public void removeOrder(int id) {

        if (headNode == null) {
            return;
        }

        if (headNode.order.orderId == id) {
            headNode = headNode.nextNode;
            return;
        }

        Node current = headNode;

        while (current.nextNode != null && current.nextNode.order.orderId != id) {
            current = current.nextNode;
        }

        if (current.nextNode != null) {
            current.nextNode = current.nextNode.nextNode;
        }
    }

    // search for an order by its ID
    public Order findOrder(int id) {

        Node current = headNode;

        while (current != null) {
            if (current.order.orderId == id) {
                return current.order;
            }

            current = current.nextNode;
        }

        return null;
    }

    // print all orders in the list
    public void printList() {

        Node current = headNode;

        while (current != null) {
            System.out.println("Order ID: " + current.order.orderId);
            System.out.println("Customer: " + current.order.customerName);
            System.out.println("Table: " + current.order.tableNumber);
            System.out.println("Item Count: " + current.order.itemCount);

            current = current.nextNode;
        }
    }


    //sorts orders using insertion sort on waiting time
    public void sortByWaitingTime() {

        //start of sorted list
        Node sorted = null;
        Node current = headNode;

        //store the next node
        while (current != null) {
            Node next = current.nextNode;

            //an older order is sorted before a newer one
            if (sorted == null || current.order.orderTime < sorted.order.orderTime) {
                current.nextNode = sorted;
                sorted = current;
            } else {
                //find correct place in sorted list.
                Node temp = sorted;
                while (temp.nextNode != null && temp.nextNode.order.orderTime <= current.order.orderTime) {
                    temp = temp.nextNode;
                }
                current.nextNode = temp.nextNode;
                temp.nextNode = current;
            }

            current = next;
        }

        headNode = sorted;
    }
}