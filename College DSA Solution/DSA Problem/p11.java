
import java.util.*;

public class p11 {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int value) {
            data = value;
            left = null;
            right = null;
        }
    }

    static void inorder(Node root, ArrayList<Integer> list) {

        if (root == null) {
            return;
        }

        inorder(root.left, list);

        list.add(root.data);

        inorder(root.right, list);
    }

    static int secondMinimum(Node root) {

        if (root == null) {
            return -1;
        }

        ArrayList<Integer> list = new ArrayList<>();

        inorder(root, list);

        int min = list.get(0);

        for (int i = 1; i < list.size(); i++) {

            if (list.get(i) != min) {
                return list.get(i);
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        int ans = secondMinimum(root);

        System.out.println("Second Minimum: " + ans);
    }
}
