
public class p1{

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 1, 4, 5, 1, 1, 1};

        int uniqueCount = 0;

        // Count unique elements
        for (int i = 0; i < arr.length; i++) {

            boolean alreadyExists = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    alreadyExists = true;
                    break;
                }
            }

            if (!alreadyExists) {
                uniqueCount++;
            }
        }

        // Find dominant numbers
        System.out.print("Dominant Numbers: ");

        for (int i = 0; i < arr.length; i++) {

            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            int frequency = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    frequency++;
                }
            }

            if (frequency > uniqueCount) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
