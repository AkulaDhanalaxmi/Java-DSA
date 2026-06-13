package Linkedlist;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class deletebyvalue {
    public static void main(String[] args){
        Node head=new Node(10);
        Node h2=new Node(20);
        Node h3=new Node(30);
        Node h4=new Node(40);
       
        head.next=h2;
        h2.next=h3;
        h3.next=h4;
    
        Node t=head;
        while(t!=null){
            System.out.println(t.data);
            t=t.next;
        }
        int value=30;
        if(head.data==value){
            head=head.next;
        }
        else{
            Node temp=head;
            while(temp.next!=null &&  temp.next.data!=value){
                temp=temp.next;
            }
            if(temp.next!=null){
                temp.next=temp.next.next;
            }
        }
        Node z=head;
        while(z!=null){
            System.out.println(z.data);
            z=z.next;
        }
        
    }
    
    
}
