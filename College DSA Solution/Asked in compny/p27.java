public class p27 {

    static int sumOfSquares(int n) {

        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + digit * digit;
            n = n / 10;
        }

        return sum;
    }

    static boolean isHappy(int n) {

        int slow = n;
        int fast = n;

        do {
            slow = sumOfSquares(slow);

            fast = sumOfSquares(fast);
            fast = sumOfSquares(fast);

        } while (slow != fast);

        return slow == 1;
    }

    public static void main(String[] args) {

        int n = 19;

        if (isHappy(n)) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not a Happy Number");
        }
    }
}