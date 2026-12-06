
class Time {

    int hours;
    int minutes;
    int seconds;

    // Constructor
    Time(int h, int m, int s) {
        hours = h;
        minutes = m;
        seconds = s;
    }

    // Convert time into total seconds
    int toTotalSeconds() {
        return hours * 3600 + minutes * 60 + seconds;
    }

    // Convert total seconds back into time
    void fromTotalSeconds(int total) {

        hours = total / 3600;

        total = total % 3600;

        minutes = total / 60;

        seconds = total % 60;
    }

    // Add seconds
    void AddSeconds(int sec) {

        int total = toTotalSeconds();

        total = total + sec;

        fromTotalSeconds(total);
    }

    // Subtract seconds
    void SubtractSeconds(int sec) {

        int total = toTotalSeconds();

        total = total - sec;

        fromTotalSeconds(total);
    }

    // Display time
    void display() {

        System.out.printf("%02d : %02d : %02d%n",
                hours, minutes, seconds);
    }
}

public class p3 {

    public static void main(String[] args) {

        Time t = new Time(2, 30, 45);

        t.AddSeconds(50);

        System.out.print("Time after adding seconds = ");
        t.display();

        t.SubtractSeconds(30);

        System.out.print("Time after subtracting seconds = ");
        t.display();
    }
}
