//insert efficient
import java.util.*;
public class queueUsingStack {
    public static void main(String[] args) {

        queueUsingStack obj = new queueUsingStack();
        MyQueue q = obj.new MyQueue();

        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println(q.peek()); // 10
        System.out.println(q.pop()); // 10
        System.out.println(q.peek()); // 20
        System.out.println(q.pop()); // 20
        System.out.println(q.empty()); // false
        System.out.println(q.pop()); // 30
        System.out.println(q.empty()); // true
    }

    public class MyQueue {

        Stack<Integer> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        public MyQueue() {

        }

        public void push(int x) {
            st1.push(x);
        }

        public int pop() {
            while (!st1.isEmpty()) {
                st2.push(st1.pop());
            }
            int removed=st2.pop();
            while (!st2.isEmpty()) {
                st1.push(st2.pop());
            }
            return removed;
        }

        public int peek() {
            while (!st1.isEmpty()) {
                st2.push(st1.pop());
            }

            int front = st2.peek();

            while (!st2.isEmpty()) {
                st1.push(st2.pop());
            }

            return front;
        }

        public boolean empty() {
            return st1.isEmpty();
        }
    }
}
