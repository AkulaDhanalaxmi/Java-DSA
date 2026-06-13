package Linkedlist;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class findandelementbyn {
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
        int s=0;
        while(t!=null){
            System.out.println(t.data);
            t=t.next;
            s++;
        }
        System.out.println("Size of linked list is: "+s);
        int n=2;
        int in=s-n;
        int i=1;
        Node c=head;
        while(i<in){
            c=c.next;
            i++;
        }
        System.out.println("Element at position "+n+" is: "+c.data);
        c.next=c.next.next;
        Node z=head;
        while(z!=null){
            System.out.println(z.data);
            z=z.next;
        }
    }

}