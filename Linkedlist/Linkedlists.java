package Linkedlist;

public class Linkedlists {
    Node head;
    Node temp;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            // head=temp=newNode;
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curNode = head;
        while (curNode.next != null) {
            curNode = curNode.next;
        }
        curNode.next = newNode;

        // Node newNode= new Node(data);
        // if(head==null){
        // head=temp=newNode;
        // }
        // else{
        // temp.next=newNode;
        // temp=newNode;
        // }
    }

    public void printList() {
        if (head == null) {
            System.out.println("empty list");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.out.println("NULL");

    }

    public void deleteFirst() {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        head = head.next;
    }

    public void deleteLast() {
        Node deleted = head;
        Node prev = null;
        if (head == null) {
            System.out.println("empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }

        while (deleted.next != null) {
            prev = deleted;
            deleted = deleted.next;
        }
        prev.next = null;

    }

    public void reverseLinkedlist() {
        Node currentNode = head;
        Node nextNode = head;
        Node prev = null;

        while (nextNode != null) {
            nextNode = nextNode.next;
            currentNode.next = prev;
            prev = currentNode;
            currentNode = nextNode;
        }
        head = prev;
    }
// useing recursion
    public Node reverseRecursion(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node newHead=reverseRecursion(head.next);
        head.next.next=head;
        head.next=null;
        return newHead;
    }


public void searchLinkedlist(int data){
    Node curNode=head;
    int index=0;
    while(curNode!=null){
        if(curNode.data==data){
            System.out.println("found "+ data+ " at "+ "index " +index);
            return ;
        }
         curNode=curNode.next;
         index++;
    }
    System.out.println("Not found ");
}
    public static void main(String[] args) {
        Linkedlists ll = new Linkedlists();
        ll.addFirst(0);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addFirst(40);
        ll.addLast(310);
        ll.addFirst(50);
        ll.addLast(300);
        // ll.deleteFirst();
        // ll.deleteLast();
        ll.printList();
        // ll.reverseLinkedlist();
        // ll.printList();
        //  ll.head = ll.reverseRecursion(ll.head); 
        // ll.printList();
        ll.searchLinkedlist(310);
        // ll.searchLinkedlist(318);
    }

}
