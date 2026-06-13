package Linkedlist;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}


public class insertattop {
    public static void main(String[] args){
        Node head=new Node(10);
        Node h2=new Node(20);
        Node h3=new Node(30);
        Node h4=new Node(40);
        h4.next=head;
        head.next=h2;
        h2.next=h3;

        Node t=h4;
        while(t!=null){
            System.out.println(t.data);
            t=t.next;
        }
        
    }
    
}
