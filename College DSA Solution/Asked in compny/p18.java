
public class p18 {

    static int mySqrt(int x) {

        if (x < 2) {
            return x;
        }

        int start = 0;
        int end = x;
        int answer = 0;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (mid <= x / mid) {

                answer = mid;
                start = mid + 1;

            } else {

                end = mid - 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        int x = 8;

        System.out.println(mySqrt(x));
    }
}
