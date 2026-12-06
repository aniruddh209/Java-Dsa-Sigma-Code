public class p60 {
    public static void main(String[] args) {
        int[] arr = {-2, 3, -4};

        int maxProduct = arr[0];
        int minProduct = arr[0];
        int answer = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int current = arr[i];

            if (current < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(current, maxProduct * current);
            minProduct = Math.min(current, minProduct * current);

            answer = Math.max(answer, maxProduct);
        }

        System.out.println(answer);
    }
}