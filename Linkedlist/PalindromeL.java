package Linkedlist;
public class PalindromeL {
    Node head;

    class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public void addNode(int data){
        Node newNode= new Node(data);
        if(head==null){
            head=newNode;
            return ;
        }
         Node curr=head;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=newNode;
    }
    public Node reverse(Node head){
        Node prev= null;
        Node curr=head;
        while(curr!=null){
            Node next= curr.next;
            curr.next= prev;
            prev= curr;
            curr=next;
        }
        return prev;
    }

    public Node findMiddle(Node head){
        Node hare=head;
        Node turtle=head;
        while(hare.next!=null && hare.next.next!=null){
            hare=hare.next.next;
            turtle=turtle.next;
        }
        return turtle;
    }
    public boolean isPalindrome(Node head)
    {
        if(head==null || head.next==null){
            return true;
        }
        Node middle=findMiddle(head);
        Node secondHalf=reverse(middle.next);
        Node firstHalf= head;
        while (secondHalf!= null) {
            if(firstHalf.data!=secondHalf.data){
                return false;
            }
            firstHalf=firstHalf.next;
            secondHalf=secondHalf.next;
        }
        return true;
    }
    public static void main(String[] args) {
        PalindromeL pl=new PalindromeL();
        pl.addNode(1);
        pl.addNode(2);
        pl.addNode(2);
        pl.addNode(1);
        boolean res=pl.isPalindrome(pl.head);
        System.out.println(res);
    }
}
