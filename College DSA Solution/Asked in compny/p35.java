
public class p35 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 1, 5, 1};

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            boolean alreadyChecked = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadyChecked = true;
                    break;
                }
            }

            if (alreadyChecked == false) {

                for (int j = i + 1; j < arr.length; j++) {

                    if (arr[i] == arr[j]) {
                        count++;
                        break;
                    }
                }
            }
        }

        System.out.println("Duplicate count = " + count);
    }
}
