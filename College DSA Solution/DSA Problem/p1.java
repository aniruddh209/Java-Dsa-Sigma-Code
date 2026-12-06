
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class p1 {

    static Node head = null;

    // Add a new node
    static void insert(int value) {

        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }
    }

    // Sort the linked list
    static void sort() {

        Node i = head;

        while (i != null) {

            Node j = i.next;

            while (j != null) {

                if (i.data > j.data) {

                    int temp = i.data;
                    i.data = j.data;
                    j.data = temp;
                }

                j = j.next;
            }

            i = i.next;
        }
    }

    // Display linked list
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

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            int value = sc.nextInt();

            insert(value);
        }

        System.out.println("Before sorting:");
        display();

        sort();

        System.out.println("After sorting:");
        display();

        sc.close();
    }
}
