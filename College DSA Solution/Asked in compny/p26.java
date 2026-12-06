
public class p26 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        int n = arr.length;
        int half = n / 2;

        int[] result = new int[n];

        int index = 0;

        for (int i = 0; i < half; i++) {

            result[index] = arr[i];
            index++;

            result[index] = arr[i + half];
            index++;
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
