package Linkedlist;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class deleteattop {

    public static void main(String[] args){
        Node head=new Node(10);
        Node h2=new Node(20);
        Node h3=new Node(30);
       
       
        head.next=h2;
        h2.next=h3;
        

        Node t=head;
        while(t!=null){
            System.out.println(t.data);
            t=t.next;
        }
        head=head.next;
         Node z=head;
        while(z!=null){
            System.out.println(z.data);
            z=z.next;
        }

        
    }
    
}

    

