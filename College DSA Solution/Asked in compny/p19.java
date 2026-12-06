public class p19 {

    static boolean isPrime(int x) {

        if (x <= 1) {
            return false;
        }

        for (int i = 2; i < x; i++) {

            if (x % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int x = 7;

        System.out.println(isPrime(x));
    }
}