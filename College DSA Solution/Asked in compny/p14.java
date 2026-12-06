
public class p14 {

    // Check whether we can place a student safely
    static boolean canPlace(boolean[][] placed, int r, int c) {

        // Check left seat
        if (c > 0 && placed[r][c - 1] == true) {
            return false;
        }

        // Check upper-left seat
        if (r > 0 && c > 0 && placed[r - 1][c - 1] == true) {
            return false;
        }

        // Check upper-right seat
        if (r > 0 && c < placed[0].length - 1
                && placed[r - 1][c + 1] == true) {
            return false;
        }

        return true;
    }

    // Find the maximum number of students
    static int findMax(char[][] seats, boolean[][] placed,
                       int index, int count) {

        int rows = seats.length;
        int cols = seats[0].length;

        // All seats have been checked
        if (index == rows * cols) {
            return count;
        }

        // Convert index into row and column
        int r = index / cols;
        int c = index % cols;

        // Choice 1: Skip this seat
        int max = findMax(seats, placed, index + 1, count);

        // Choice 2: Place a student
        if (seats[r][c] == '.' && canPlace(placed, r, c)) {

            placed[r][c] = true;

            int result = findMax(seats, placed, index + 1, count + 1);

            if (result > max) {
                max = result;
            }

            // Remove the student and undo the choice
            placed[r][c] = false;
        }

        return max;
    }

    public static void main(String[] args) {

        char[][] seats = {
            {'#', '.', '#', '#', '.', '#'},
            {'.', '#', '#', '#', '#', '.'},
            {'#', '.', '#', '#', '.', '#'}
        };

        boolean[][] placed = new boolean[seats.length][seats[0].length];

        int answer = findMax(seats, placed, 0, 0);

        System.out.println("Maximum Students: " + answer);
    }
}
