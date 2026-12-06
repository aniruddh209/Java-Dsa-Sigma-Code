
import java.util.Scanner;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class p3 {

    static Node head = null;

    // Insert at end
    static void insert(int value) {

        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    // Display a list
    static void display(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Add a node at the end of another list
    static Node addNode(Node head, Node newNode) {

        if (head == null) {
            return newNode;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }

    // Divide into odd and even lists
    static void divide() {

        Node oddHead = null;
        Node evenHead = null;

        Node temp = head;

        while (temp != null) {

            Node nextNode = temp.next;

            // Separate the current node
            temp.next = null;
            temp.prev = null;

            if (temp.data % 2 != 0) {
                oddHead = addNode(oddHead, temp);
            } else {
                evenHead = addNode(evenHead, temp);
            }

            temp = nextNode;
        }

        System.out.println("Odd list:");
        display(oddHead);

        System.out.println("Even list:");
        display(evenHead);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter values:");

        for (int i = 0; i < n; i++) {
            insert(sc.nextInt());
        }

        System.out.println("Original list:");
        display(head);

        divide();

        sc.close();
    }
}
