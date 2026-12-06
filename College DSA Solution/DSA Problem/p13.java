
import java.util.Scanner;

public class p13 {

    // Node represents one element of the Binary Search Tree
    static class Node {

        int data;       // Stores the value of the node
        Node left;      // Reference to the left child
        Node right;     // Reference to the right child

        // Constructor: creates a new node
        Node(int value) {
            data = value;
            left = null;
            right = null;
        }
    }

    // INSERT OPERATION
    static Node insert(Node root, int value) {

        // Base case: if position is empty, create a new node
        if (root == null) {
            return new Node(value);
        }

        // If value is smaller, insert into the left subtree
        if (value < root.data) {
            root.left = insert(root.left, value);
        }

        // If value is greater, insert into the right subtree
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        // Return the updated root of this subtree
        // Duplicate values are ignored in this program
        return root;
    }

    // FIND MINIMUM NODE IN A SUBTREE
    static Node findMin(Node root) {

        // The smallest value in a BST is the leftmost node
        while (root.left != null) {
            root = root.left;
        }

        // Return the smallest node
        return root;
    }

    // DELETE OPERATION
    static Node delete(Node root, int value) {

        // Base case: value was not found (empty subtree)
        if (root == null) {
            return null;
        }

        // CASE 1: Search in the left subtree
        if (value < root.data) {

            // Delete from the left subtree
            // Store the returned subtree back in root.left
            root.left = delete(root.left, value);
        }

        // CASE 2: Search in the right subtree
        else if (value > root.data) {

            // Delete from the right subtree
            // Store the returned subtree back in root.right
            root.right = delete(root.right, value);
        }

        // CASE 3: Value found
        else {

            // CASE 3A: Node has no children (leaf node)
            if (root.left == null && root.right == null) {

                // Return null to disconnect this node
                return null;
            }

            // CASE 3B: Node has only a right child
            if (root.left == null) {

                // Return right child to replace the deleted node
                return root.right;
            }

            // CASE 3C: Node has only a left child
            if (root.right == null) {

                // Return left child to replace the deleted node
                return root.left;
            }

            // CASE 3D: Node has two children

            // Find the smallest node in the right subtree
            // This node is called the inorder successor
            Node successor = findMin(root.right);

            // Copy successor's value into the node being deleted
            root.data = successor.data;

            // Delete the original successor node from the right subtree
            root.right = delete(root.right, successor.data);
        }

        // Return the updated root of this subtree to its parent
        return root;
    }

    // INORDER TRAVERSAL: Left -> Root -> Right
    static void inorder(Node root) {

        // Stop if the current node is empty
        if (root == null) {
            return;
        }

        // Visit left subtree
        inorder(root.left);

        // Print current node
        System.out.print(root.data + " ");

        // Visit right subtree
        inorder(root.right);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initially, the BST is empty
        Node root = null;

        // Take the number of values from the user
        System.out.print("How many values do you want to insert? ");
        int n = sc.nextInt();

        // Insert multiple values into the BST
        System.out.println("Enter " + n + " values:");

        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();

            // Insert value and update the root
            root = insert(root, value);
        }

        // Display the original BST in sorted order
        System.out.print("Initial BST: ");
        inorder(root);

        // Take a new value to insert
        System.out.print("\nEnter value to insert: ");
        int newValue = sc.nextInt();

        // Perform insertion
        root = insert(root, newValue);

        // Display BST after insertion
        System.out.print("After insertion: ");
        inorder(root);

        // Take a value to delete
        System.out.print("\nEnter value to delete: ");
        int deleteValue = sc.nextInt();

        // Perform deletion and update the root
        root = delete(root, deleteValue);

        // Display BST after deletion
        System.out.print("After deletion: ");
        inorder(root);

        // Close Scanner
        sc.close();
    }
}
