
public class p37 {
    public static void main(String[] args) {

        int[] a = {2, 3, 6, 7, 9};
        int[] b = {1, 4, 8, 10};

        int k = 5;

        int i = 0;
        int j = 0;
        int count = 0;
        int answer = -1;

        while (count < k) {

            if (i < a.length && j < b.length) {

                if (a[i] < b[j]) {
                    answer = a[i];
                    i++;
                } else {
                    answer = b[j];
                    j++;
                }

            } else if (i < a.length) {

                answer = a[i];
                i++;

            } else {

                answer = b[j];
                j++;
            }

            count++;
        }

        System.out.println("Kth element = " + answer);
    }
}
