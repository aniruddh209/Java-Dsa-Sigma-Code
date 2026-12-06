public class p55 {

    static String[] words = {
        "zero", "one", "two", "three", "four",
        "five", "six", "seven", "eight", "nine",
        "ten", "eleven", "twelve", "thirteen",
        "fourteen", "fifteen", "sixteen",
        "seventeen", "eighteen", "nineteen",
        "twenty", "twenty-one", "twenty-two",
        "twenty-three", "twenty-four", "twenty-five",
        "twenty-six", "twenty-seven", "twenty-eight",
        "twenty-nine"
    };

    public static void main(String[] args) {
        int h = 5;
        int m = 47;

        if (m == 0) {
            System.out.println(words[h] + " o' clock");
        } else if (m == 15) {
            System.out.println("quarter past " + words[h]);
        } else if (m == 30) {
            System.out.println("half past " + words[h]);
        } else if (m == 45) {
            int nextHour = h == 11 ? 12 : h + 1;
            System.out.println("quarter to " + words[nextHour]);
        } else if (m < 30) {
            String unit = m == 1 ? " minute" : " minutes";
            System.out.println(words[m] + unit + " past " + words[h]);
        } else {
            int remaining = 60 - m;
            int nextHour = h == 11 ? 12 : h + 1;
            String unit = remaining == 1 ? " minute" : " minutes";
            System.out.println(words[remaining] + unit + " to " + words[nextHour]);
        }
    }
}