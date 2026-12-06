
public class DLL {

    Node head;

    private class Node {

        int val;
        Node next;
        Node prev;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertAtFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        }
        head = node;
    }

    public void disply() {
        Node node = head;
        Node last = null;
        while (node != null) {
            System.out.print(node.val + "->");
            last = node;
            node = node.next;
        }
        System.out.println("End");
        // System.out.println("Print revesed----");
        // while (last != null) {
        //     System.out.print(last.val + "->");
        //     last = last.prev;
        // }
        // System.out.println("Start");
    }

    public void insertAtLast(int val) {
        Node node = new Node(val);
        if (head == null) {
            insertAtFirst(val);
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;
        node.prev = temp;
        node.next = null;
    }

    public void insertinbetween(int val, int index) {
        Node node = new Node(val);
        if (index == 0) {
            insertAtFirst(val);
            return;
        }
        Node len = head;
        while (len.next != null) {
            len = len.next;
        }
        if (index == len.val) {
            insertAtLast(val);
            return;
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
        node.prev = temp;
        node.next.prev=node;

    }
}
