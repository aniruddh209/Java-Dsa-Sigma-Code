
public class p47 {
    public static void main(String[] args) {

        int[] arr = {2, 3, -8, 7, -1, 2, 3};

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (currentSum + arr[i] < arr[i]) {
                currentSum = arr[i];
            } else {
                currentSum = currentSum + arr[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Maximum subarray sum = " + maxSum);
    }
}
