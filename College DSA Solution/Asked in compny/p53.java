public class p53 {
    public static void main(String[] args) {
        int[] a = {1, 2, 1, 3, 1};
        int[] b = {3, 1, 3, 4, 1};

        for (int i = 0; i < a.length; i++) {

            boolean foundInB = false;
            boolean alreadyPrinted = false;

            // Check whether a[i] exists in b
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    foundInB = true;
                    break;
                }
            }

            // Check whether this value was already printed
            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (foundInB && !alreadyPrinted) {
                System.out.print(a[i] + " ");
            }
        }
    }
}