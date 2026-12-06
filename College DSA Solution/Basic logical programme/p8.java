
import java.util.Scanner;

public class p8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours (0-23): ");
        int h = sc.nextInt();

        System.out.print("Enter minutes (0-59): ");
        int m = sc.nextInt();

        if (h < 0 || h > 23 || m < 0 || m > 59) {
            System.out.println("Invalid time");
            return;
        }

        h = h % 12;

        double hourAngle = (h * 30) + (m * 0.5);
        double minuteAngle = m * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Angle = " + angle + " degrees");

        sc.close();
    }
}
