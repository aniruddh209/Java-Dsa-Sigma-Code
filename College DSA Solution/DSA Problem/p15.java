
public class p15 {

    // Node class
    static class Node {

        int data;
        Node left, right;

        // Constructor
        Node(int value) {
            data = value;
            left = null;
            right = null;
        }
    }

    // Method to invert the binary tree
    static Node invertTree(Node root) {

        // Step 1: If node is null, stop recursion
        if (root == null) {
            return null;
        }

        // Step 2: Store the left child temporarily
        Node temp = root.left;

        // Step 3: Put right child on the left side
        root.left = root.right;

        // Step 4: Put old left child on the right side
        root.right = temp;

        // Step 5: Invert the left subtree
        invertTree(root.left);

        // Step 6: Invert the right subtree
        invertTree(root.right);

        // Step 7: Return the updated root
        return root;
    }

    // Print tree using preorder traversal
    static void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

        // Create the original binary tree
        Node root = new Node(4);

        root.left = new Node(2);
        root.right = new Node(7);

        root.left.left = new Node(1);
        root.left.right = new Node(3);

        root.right.left = new Node(6);
        root.right.right = new Node(9);

        // Print original tree
        System.out.print("Before Inversion: ");
        preorder(root);

        // Invert the tree
        root = invertTree(root);

        // Print inverted tree
        System.out.print("\nAfter Inversion: ");
        preorder(root);
    }
}
