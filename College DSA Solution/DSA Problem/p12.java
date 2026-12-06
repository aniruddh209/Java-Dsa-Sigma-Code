
import java.util.*;

public class p12 {

    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = null;
            right = null;
        }
    }

    // Step 1: Inorder traversal
    static void inorder(Node root, ArrayList<Integer> list) {

        if (root == null) {
            return;
        }

        inorder(root.left, list);

        list.add(root.data);

        inorder(root.right, list);
    }

    // Step 2: Find all modes
    static ArrayList<Integer> findModes(Node root) {

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> modes = new ArrayList<>();

        inorder(root, list);

        int maxFreq = 0;
        int i = 0;

        while (i < list.size()) {

            int current = list.get(i);
            int count = 0;

            // Count same consecutive values
            while (i < list.size() && list.get(i) == current) {
                count++;
                i++;
            }

            if (count > maxFreq) {

                maxFreq = count;

                modes.clear();

                modes.add(current);

            } else if (count == maxFreq) {

                modes.add(current);
            }
        }

        return modes;
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.right = new Node(2);
        root.right.left = new Node(2);

        ArrayList<Integer> result = findModes(root);

        System.out.println("Modes: " + result);
    }
}
