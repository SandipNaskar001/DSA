package Linkedlist;

public class ListCycle {
    Node head;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void addNode(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }

    public boolean hascycle(Node head) {
        if (head == null) {
            return false;
        }
        Node hare = head;
        Node turtle = head;
        while (hare != null && hare.next != null) {
            hare = hare.next.next;
            turtle = turtle.next;
            if (hare == turtle) {
                return true;
            }

        }
        return false;
    }

    public static void main(String[] args) {
        ListCycle lc = new ListCycle();
        lc.addNode(1);
        lc.addNode(4);
        lc.addNode(5);
        lc.addNode(7);
        
        Node last = lc.head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = lc.head;

        boolean hascycle=lc.hascycle(lc.head);
        System.out.println("has cycle: " +hascycle);
    }
}
