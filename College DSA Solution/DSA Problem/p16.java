
import java.util.ArrayList;

public class p16 {

    // Linked List Node
    static class ListNode {

        int data;
        ListNode next;

        ListNode(int value) {
            data = value;
            next = null;
        }
    }

    // Binary Search Tree Node
    static class TreeNode {

        int data;
        TreeNode left, right;

        TreeNode(int value) {
            data = value;
            left = null;
            right = null;
        }
    }

    // Step 1: Convert Linked List into ArrayList
    static ArrayList<Integer> convertToArray(ListNode head) {

        ArrayList<Integer> list = new ArrayList<>();

        // Start from the head of the linked list
        ListNode temp = head;

        // Visit every linked list node
        while (temp != null) {

            // Add current node's value
            list.add(temp.data);

            // Move to next node
            temp = temp.next;
        }

        return list;
    }

    // Step 2: Convert ArrayList into Height Balanced BST
    static TreeNode buildBST(
            ArrayList<Integer> list, int start, int end) {

        // Base case: no elements left
        if (start > end) {
            return null;
        }

        // Find the middle index
        // +1 chooses the upper middle when there are two middle values
        int mid = (start + end + 1) / 2;

        // Create a node using the middle value
        TreeNode root = new TreeNode(list.get(mid));

        // Build left subtree using left half
        root.left = buildBST(list, start, mid - 1);

        // Build right subtree using right half
        root.right = buildBST(list, mid + 1, end);

        // Return the root of this subtree
        return root;
    }

    // Step 3: Convert Linked List into BST
    static TreeNode sortedListToBST(ListNode head) {

        // Convert linked list into ArrayList
        ArrayList<Integer> list = convertToArray(head);

        // Build BST using the complete ArrayList
        return buildBST(list, 0, list.size() - 1);
    }

    // Print BST using inorder traversal
    static void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.data + " ");

        inorder(root.right);
    }

    public static void main(String[] args) {

        // Create sorted linked list
        ListNode head = new ListNode(-10);

        head.next = new ListNode(-3);
        head.next.next = new ListNode(0);
        head.next.next.next = new ListNode(5);
        head.next.next.next.next = new ListNode(9);

        // Convert Linked List into BST
        TreeNode root = sortedListToBST(head);

        // Print BST using inorder traversal
        System.out.print("Inorder Traversal: ");
        inorder(root);
    }
}
