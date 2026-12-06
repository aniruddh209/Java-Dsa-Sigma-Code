public class p69 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2};

        if (arr.length < 2) {
            System.out.println("At least two elements required");
            return;
        }

        int minMoves = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                int difference = Math.abs(arr[i] - arr[j]);

                if (difference < minMoves) {
                    minMoves = difference;
                }
            }
        }

        System.out.println(minMoves);
    }
}