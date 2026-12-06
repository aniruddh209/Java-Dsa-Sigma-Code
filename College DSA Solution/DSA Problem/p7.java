import java.util.*;

public class p7 {
    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    void push(int val) {
        q2.add(val);

        while (!q1.isEmpty()) {
            q2.add(q1.remove());
        }

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    int pop() {
        if (q1.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return q1.remove();
    }

    public static void main(String[] args) {
        p7 a = new p7();
        a.push(1);
        a.push(2);
        a.push(3);

        int ans = a.pop();
        System.out.println(ans);

    }
}
