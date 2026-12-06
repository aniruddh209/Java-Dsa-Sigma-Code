
public class SLL {

    private Node head;
    private Node tail;
    private int length;

    public SLL() {
        this.length = 0;
    }

    private class Node {

        private int value;
        private Node next;

        // constructor 1
        private Node(int value) {
            this.value = value;
        }

        // constructor 2
        private Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = head;
        }
        length++;
    }

    public void insertatlast(int val) {
        if (tail == null) {
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node; 
        length++;
    }

    public void disply() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("End");
    }

    public void insertMiddle(int val, int index) {
        if (index == 0) {
            insertFirst(val);
            return;
        }
        if (index == length) {
            insertatlast(val);
            return;
        }

        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        Node node = new Node(val, temp.next);
        temp.next = node;
        length++;

    }

    public void removeFirst() {
        int value = head.value;
        if (head == null) {
            tail = null;
        }
        head = head.next;
        length--;
        System.out.println("Removed element=" + value);
    }

    public void removeLast() {
        int value = tail.value;
        if (head == null) {
            return;
        }
        Node temp = head;
        for (int i = 1; i < length - 1; i++) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
        length--;
        System.out.println("Removed element=" + value);
    }
    public void removebetween(int index){
          if (index == 0) {
            removeFirst();
            return;
        }
        if (index == length-1) {
            removeLast(); 
            return;
        }
        Node temp=head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        int value=temp.next.value;
        temp.next=temp.next.next;
        length--;
        System.out.println("Removed element="+value);
    }
}
