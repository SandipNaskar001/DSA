package Linkedlist;

// remove nth element end of list n=2
public class RemoveList {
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

    public Node removeFromEnd(Node head, int n) {
        if (head.next == null) {
            return null;

        }
        int size = 0;
        Node curr = head;
        while (curr != null) {
            curr = curr.next;
            size++;
        }
        if (n == size) {
            return head.next; 
        }
        int indexSearch = size - n;

        Node prev = head;
        int i = 1;
        while (i < indexSearch) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return head;
    }
   public void printList() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        RemoveList rl = new RemoveList();
        rl.addNode(1);
        rl.addNode(2);
        rl.addNode(3);
        rl.addNode(4);
        rl.addNode(5);
          System.out.println("Original List:");
        rl.printList();
        rl.head = rl.removeFromEnd(rl.head, 2);
         System.out.println("After removing 2nd from end:");
        rl.printList();
    }
}
