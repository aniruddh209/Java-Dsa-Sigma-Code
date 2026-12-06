
public class p28 {

    // Check whether a number is prime
    static boolean isPrime(int num) {

        if (num <= 1) {
            return false;
        }

        for (int i = 2; i < num; i++) {

            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Count how many times a digit appears
    static int countDigit(int num, int digit) {

        int count = 0;

        while (num > 0) {

            int lastDigit = num % 10;

            if (lastDigit == digit) {
                count++;
            }

            num = num / 10;
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 3;

        for (int i = 99999; i >= 10000; i--) {

            if (isPrime(i) && countDigit(i, n) == 2) {

                System.out.println(i);
                break;
            }
        }
    }
}
