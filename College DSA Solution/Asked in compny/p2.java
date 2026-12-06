
public class p2 {
    public static void main(String[] args) {

        int[] arr = {10, 5, 20, 8, 15};

        // Initialize four variables
        long max = Long.MIN_VALUE;
        long secondMax = Long.MIN_VALUE;

        long min = Long.MAX_VALUE;
        long secondMin = Long.MAX_VALUE;

        // Traverse the array
        for (int i = 0; i < arr.length; i++) {

            // Find maximum and second maximum
            if (arr[i] > max) {

                secondMax = max;
                max = arr[i];

            } else if (arr[i] < max && arr[i] > secondMax) {

                secondMax = arr[i];
            }

            // Find minimum and second minimum
            if (arr[i] < min) {

                secondMin = min;
                min = arr[i];

            } else if (arr[i] > min && arr[i] < secondMin) {

                secondMin = arr[i];
            }
        }

        // Print the results
        System.out.println("Maximum = " + max);
        System.out.println("Second Maximum = " + secondMax);
        System.out.println("Minimum = " + min);
        System.out.println("Second Minimum = " + secondMin);
    }
}
