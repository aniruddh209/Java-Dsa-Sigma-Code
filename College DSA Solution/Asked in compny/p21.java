
public class p21 {

    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 4};

        for (int i = 0; i < arr.length; i++) {

            int answer = -1;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] > arr[i]) {
                    answer = arr[j];
                    break;
                }
            }

            System.out.println(arr[i] + " -> " + answer);
        }
    }
}
