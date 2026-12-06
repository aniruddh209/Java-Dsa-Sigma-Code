
public class p11 {

    public static void main(String[] args) {

        int[] arr = {3, 30, 34, 5, 9};

        // Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                String first = "" + arr[j] + arr[j + 1];
                String second = "" + arr[j + 1] + arr[j];

                if (first.compareTo(second) < 0) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Join all numbers into one String
        String result = "";

        for (int i = 0; i < arr.length; i++) {
            result = result + arr[i];
        }

        System.out.println("Largest Number: " + result);
    }
}
