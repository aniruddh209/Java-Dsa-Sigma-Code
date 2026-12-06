class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class p4 {

    static Node addNumbers(Node l1, Node l2) {

        Node result = null;
        Node tail = null;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int sum = carry;

            if (l1 != null) {
                sum = sum + l1.data;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum = sum + l2.data;
                l2 = l2.next;
            }

            int digit = sum % 10;
            carry = sum / 10;

            Node newNode = new Node(digit);

            if (result == null) {
                result = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return result;
    }

    static void display(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    static Node createList(int[] arr) {
        Node head = null;
        Node tail = null;

        for (int value : arr) {
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }

    public static void main(String[] args) {

        int[] a = {2, 4, 3};
        int[] b = {5, 6, 4};

        Node l1 = createList(a);
        Node l2 = createList(b);

        System.out.println("First Number:");
        display(l1);

        System.out.println("Second Number:");
        display(l2);

        Node result = addNumbers(l1, l2);

        System.out.println("Addition Result:");
        display(result);
    }
}