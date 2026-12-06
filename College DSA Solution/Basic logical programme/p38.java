

public class p38 {

    static int checkArray(int[] arr) {

        // Check ascending order
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return 0;
            }
        }

        // Check whether any value occurs at least 3 times
        int count = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            if (count >= 3) {
                return 1;
            }
        }

        return 0;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2};

        System.out.println(checkArray(arr));

    }
}
