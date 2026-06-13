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

public class count {
    public static void main(String[] args) {

        // build tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int level = 0;

        while (!q.isEmpty()) {

            int size = q.size(); // nodes in current level
            int count = 0;

            for (int i = 0; i < size; i++) {
                Node curr = q.remove();
                count++;

                if (curr.left != null)
                    q.add(curr.left);
                if (curr.right != null)
                    q.add(curr.right);
            }

            System.out.println("Level " + level + " count = " + count);
            level++;
        }
    }
}

