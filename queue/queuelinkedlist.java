package queue;
import java.util.Queue;
import java.util.LinkedList;
public class queuelinkedlist {
    



    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        // enqueue
        q.add(10);
        q.add(20);
        q.add(30);

        System.out.println(q);   // [10, 20, 30]

        // dequeue
        q.remove();
        System.out.println(q);   // [20, 30]

        // peek
        System.out.println(q.peek()); // 20
    }
}
