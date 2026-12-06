
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class p2{

    static Node head = null;

    // Insert into sorted linked list
    static void insert(int value) {

        Node newNode = new Node(value);

        // Case 1: Insert at beginning
        if (head == null || value <= head.data) {
            newNode.next = head;
            head = newNode;
            return;
        }

        // Case 2: Find correct position
        Node temp = head;

        while (temp.next != null && temp.next.data < value) {
            temp = temp.next;
        }

        // Insert the new node
        newNode.next = temp.next;
        temp.next = newNode;
    }

    static void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter sorted values:");

        for (int i = 0; i < n; i++) {
            insert(sc.nextInt());
        }

        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        insert(value);

        System.out.println("Updated linked list:");
        display();

        sc.close();
    }
}
