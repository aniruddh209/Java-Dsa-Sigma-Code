
public class minimum {

    public static void main(String[] args) {
        int[] arr = {3, 4, 2, 6, 5, 4};
        int min =arr[0];
        int i=0;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    min = arr[j];
                }
        }
        System.out.println(min);
    }
}
