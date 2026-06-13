package queue;
import java.util.Queue;
import java.util.ArrayDeque;
public class arraydequeue {
    

    public static void main(String[] args) {

        Queue<Integer> q = new ArrayDeque<>();

        // enqueue
        q.offer(10);
        q.offer(20);
        q.offer(30);

        System.out.println(q);   // [10, 20, 30]

        // dequeue
        q.poll();
        System.out.println(q);   // [20, 30]

        // peek
        System.out.println(q.peek()); // 20
    }
}
