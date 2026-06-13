package Stacks.Array;
class Stack{
    int a[];
    int size;
    int top;
    Stack(int size){
        this.size=size;
        a=new int[size];
        top=-1;
    }
    void push(int  data){
        if(top==size-1){
            System.out.println("Stack Overflow");
        }else{
            top++;
            a[top]=data;
        }

    }
    void pop(){
        if(top==-1){
            System.out.println("Stack Underflow");
        }else{
            top--;
        }
    }
    void peek(){
        if(top==-1){
            System.out.println("Stack is empty");
        }else{
            System.out.println(a[top]);
        }
    }

    void display(){
        for(int i=top;i>=0;i--){
            System.out.println(a[i]);
        }
    }
    
}

public class display {
    public static void main(String[] args){
        Stack s=new Stack(5);
        s.push(10);
        s.push(20);
        s.display();
        s.pop();
        s.peek();
    }
    
}
