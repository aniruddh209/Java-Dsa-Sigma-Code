
public class p15 {

    static int findDuplicate(int[] nums) {

        boolean[] seen = new boolean[nums.length];

        for (int i = 0; i < nums.length; i++) {

            int number = nums[i];

            if (seen[number] == true) {
                return number;
            }

            seen[number] = true;
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {1, 3, 4, 2, 2};

        int answer = findDuplicate(nums);

        System.out.println(answer);
    }
}
