package Linkedlist;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class middlevalueodd {
    public static void main(String[] args){
        Node head=new Node(10);
        Node h2=new Node(20);
        Node h3=new Node(30);
        Node h4=new Node(40);
        Node h5=new Node(50);
       
        head.next=h2;
        h2.next=h3;
        h3.next=h4;
        h4.next=h5;
        Node t=head;
        while(t!=null){
            System.out.println(t.data);
            t=t.next;
        }
       
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println("Middle value is: "+slow.data);
        
    }
}