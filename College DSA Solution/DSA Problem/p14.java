
import java.util.Scanner;

public class p14 {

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

    // Insert values into BST
    static Node insert(Node root, int value) {

        // If position is empty, create new node
        if (root == null) {
            return new Node(value);
        }

        // Smaller value goes to left
        if (value < root.data) {
            root.left = insert(root.left, value);
        }

        // Greater value goes to right
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        // Return updated root
        return root;
    }

    // INORDER: Left -> Root -> Right
    static void inorder(Node root) {

        // Base condition
        if (root == null) {
            return;
        }

        // First visit left subtree
        inorder(root.left);

        // Second print current node
        System.out.print(root.data + " ");

        // Third visit right subtree
        inorder(root.right);
    }

    // PREORDER: Root -> Left -> Right
    static void preorder(Node root) {

        // Base condition
        if (root == null) {
            return;
        }

        // First print current node
        System.out.print(root.data + " ");

        // Second visit left subtree
        preorder(root.left);

        // Third visit right subtree
        preorder(root.right);
    }

    // POSTORDER: Left -> Right -> Root
    static void postorder(Node root) {

        // Base condition
        if (root == null) {
            return;
        }

        // First visit left subtree
        postorder(root.left);

        // Second visit right subtree
        postorder(root.right);

        // Third print current node
        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node root = null;

        // Take number of nodes
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        // Take values and create BST
        System.out.println("Enter values:");

        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();

            root = insert(root, value);
        }

        // Perform inorder traversal
        System.out.print("Inorder: ");
        inorder(root);

        // Perform preorder traversal
        System.out.print("\nPreorder: ");
        preorder(root);

        // Perform postorder traversal
        System.out.print("\nPostorder: ");
        postorder(root);

        sc.close();
    }
}
