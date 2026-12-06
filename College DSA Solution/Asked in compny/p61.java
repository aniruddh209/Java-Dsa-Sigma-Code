public class p61 {
    public static void main(String[] args) {

        int[][] arr = {
            {0, 0, 1, 1},
            {0, 1, 1, 1},
            {0, 0, 0, 1}
        };

        int maxOnes = -1;
        int answer = -1;

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr[i].length; j++) {

                if (arr[i][j] == 1) {
                    count++;
                }
            }

            if (count > maxOnes) {
                maxOnes = count;
                answer = i;
            }
        }

        System.out.println(answer);
    }
}