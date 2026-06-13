package queue.slidingwindowww;
import java.util.*;


class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class mindepth {
    public static void main(String[] args) {

        // build tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.left = new Node(4);

        System.out.println(minDepth(root));
    }

    static int minDepth(Node root) {

        if (root == null)
            return 0;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int depth = 1;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {
                Node curr = q.remove();

                // leaf node found
                if (curr.left == null && curr.right == null) {
                    return depth;
                }

                if (curr.left != null)
                    q.add(curr.left);

                if (curr.right != null)
                    q.add(curr.right);
            }
            depth++;
        }
        return depth;
    }
}

