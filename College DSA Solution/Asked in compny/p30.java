
public class p30 {

    public static void main(String[] args) {

        int[] arr = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum = totalSum + arr[i];
        }

        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {

                System.out.println("Pivot Index: " + i);
                return;
            }

            leftSum = leftSum + arr[i];
        }

        System.out.println("Pivot index not found");
    }
}
