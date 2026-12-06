
public class p12 {

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 1, 4};

        int maxReach = 0;
        boolean canReach = true;

        for (int i = 0; i < arr.length; i++) {

            // Check whether current index is reachable
            if (i > maxReach) {
                canReach = false;
                break;
            }

            // Calculate farthest reachable index
            int reach = i + arr[i];

            if (reach > maxReach) {
                maxReach = reach;
            }

            // Check whether last index is reachable
            if (maxReach >= arr.length - 1) {
                break;
            }
        }

        System.out.println(canReach);
    }
}

