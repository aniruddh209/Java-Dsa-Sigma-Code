import java.util.Scanner;

public class p61 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            if (!Character.isLetter(arr[left])) {
                left++;
            }

            else if (!Character.isLetter(arr[right])) {
                right--;
            }

            else {
                char temp = arr[left];

                arr[left] = arr[right];

                arr[right] = temp;

                left++;
                right--;
            }
        }

        System.out.println("Output: " + new String(arr));

        sc.close();
    }
}