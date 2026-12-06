
public class p36 {
    public static void main(String[] args) {

        int[] skills = {1, 3, 6};

        int minHours = Integer.MAX_VALUE;

        for (int i = 0; i < skills.length; i++) {

            for (int j = i + 1; j < skills.length; j++) {

                int difference = skills[i] - skills[j];

                if (difference < 0) {
                    difference = -difference;
                }

                if (difference < minHours) {
                    minHours = difference;
                }
            }
        }

        System.out.println("Minimum training hours = " + minHours);
    }
}
