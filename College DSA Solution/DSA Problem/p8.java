
import java.util.*;

public class p8 {

    // Create two stacks
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    // Insert element into Queue
    void enqueue(int x) {

        s1.push(x);
    }

    // Remove element from Queue
    int dequeue() {

        // Check if both stacks are empty
        if (s1.isEmpty() && s2.isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        // Transfer elements only when s2 is empty
        if (s2.isEmpty()) {

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        // Remove and return the front element
        return s2.pop();
    }

    // Main method
    public static void main(String[] args) {

        p8 q = new p8();

        // Insert elements
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        // Remove elements
        System.out.println("Removed: " + q.dequeue());
        System.out.println("Removed: " + q.dequeue());
        System.out.println("Removed: " + q.dequeue());
    }
}
