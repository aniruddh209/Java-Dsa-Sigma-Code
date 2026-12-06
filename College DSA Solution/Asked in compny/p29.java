
public class p29 {

    public static void main(String[] args) {

        int[] red = {3, 5, 2};
        int[] blue = {4, 1, 6};

        int redSum = red[0];
        int blueSum = blue[0];

        for (int i = 1; i < red.length; i++) {

            int newRed = redSum;
            int newBlue = blueSum;

            redSum = red[i] + newBlue;
            blueSum = blue[i] + newRed;
        }

        int answer;

        if (redSum > blueSum) {
            answer = redSum;
        } else {
            answer = blueSum;
        }

        System.out.println(answer);
    }
}
