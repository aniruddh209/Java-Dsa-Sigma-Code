public class p33 {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }

        int maxSum = sum;

        for (int i = k; i < arr.length; i++) {

            sum = sum - arr[i - k];
            sum = sum + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Maximum sum = " + maxSum);
    }
}