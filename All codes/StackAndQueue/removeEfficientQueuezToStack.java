import java.util.*;
public class removeEfficientQueuezToStack {
     public static void main(String[] args) {

        removeEfficientQueuezToStack obj = new removeEfficientQueuezToStack();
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
            while (!st1.isEmpty()) {
                st2.push(st1.pop());
            }
            st1.push(x);

             while (!st2.isEmpty()) {
                st1.push(st2.pop());
            }
        }

        public int pop() {
          return st1.pop();
        }

        public int peek() {
           
            return st1.peek();
        }

        public boolean empty() {
            return st1.isEmpty();
        }
    }
}
//10
//20
//30