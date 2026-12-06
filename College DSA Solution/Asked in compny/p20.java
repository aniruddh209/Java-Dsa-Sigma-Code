public class p20 {

    static int trailingZeroes(int n) {

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        int count = 0;

        while (fact % 10 == 0 && fact > 0) {

            count++;
            fact = fact / 10;
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println(trailingZeroes(n));
    }
}