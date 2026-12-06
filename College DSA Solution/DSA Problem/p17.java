
public class p17 {

    // 1. Create a Node class for the Binary Tree
    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = null;
            right = null;
        }
    }

    // 2. Find the position of a value in the inorder array
    static int findPosition(int[] inorder, int value,
                            int start, int end) {

        for (int i = start; i <= end; i++) {
            if (inorder[i] == value) {
                return i;
            }
        }

        return -1;
    }

    // 3. This variable tracks the current postorder index
    static int postIndex;

    // 4. Build the Binary Tree
    static Node buildTree(int[] inorder, int[] postorder,
                          int start, int end) {

        // Base case: no elements are left
        if (start > end) {
            return null;
        }

        // Take the last unused value from postorder
        int value = postorder[postIndex];

        // Move one position backwards
        postIndex--;

        // Create the root node
        Node root = new Node(value);

        // Find this root value in inorder
        int position = findPosition(
            inorder, value, start, end
        );

        // IMPORTANT:
        // We read postorder backwards.
        // Backwards order = Root -> Right -> Left.
        // So, build the RIGHT subtree first.

        root.right = buildTree(
            inorder, postorder, position + 1, end
        );

        // After completing the right subtree,
        // build the LEFT subtree.

        root.left = buildTree(
            inorder, postorder, start, position - 1
        );

        // Return the completed subtree
        return root;
    }

    // 5. Print the tree using preorder traversal
    static void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorder(root.left);
        preorder(root.right);
    }

    // 6. Main method
    public static void main(String[] args) {

        int[] inorder = {4, 2, 5, 1, 6, 3, 7};

        int[] postorder = {4, 5, 2, 6, 7, 3, 1};

        // Start from the last index of postorder
        postIndex = postorder.length - 1;

        // Build the complete Binary Tree
        Node root = buildTree(
            inorder,
            postorder,
            0,
            inorder.length - 1
        );

        // Print the constructed tree
        System.out.print("Preorder Traversal: ");
        preorder(root);
    }
}
