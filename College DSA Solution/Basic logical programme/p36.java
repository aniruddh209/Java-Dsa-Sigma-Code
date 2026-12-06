
import java.util.Arrays;
import java.util.Scanner;

public class p36 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        char[] digits = String.valueOf(num).toCharArray();

        Arrays.sort(digits);

        if (digits[0] == '0') {

            for (int i = 1; i < digits.length; i++) {

                if (digits[i] != '0') {

                    char temp = digits[0];
                    digits[0] = digits[i];
                    digits[i] = temp;

                    break;
                }
            }
        }

        String result = new String(digits);

        System.out.println("Smallest number: " + result);

        sc.close();
    }
}






// import java.util.Scanner;

// public class p36 {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter number: ");
//         int num = sc.nextInt();

//         char[] digits = String.valueOf(num).toCharArray();

//         // Manual sorting using Bubble Sort
//         for (int i = 0; i < digits.length - 1; i++) {

//             for (int j = 0; j < digits.length - 1 - i; j++) {

//                 if (digits[j] > digits[j + 1]) {

//                     char temp = digits[j];
//                     digits[j] = digits[j + 1];
//                     digits[j + 1] = temp;
//                 }
//             }
//         }

//         // Avoid leading zero
//         if (digits[0] == '0') {

//             for (int i = 1; i < digits.length; i++) {

//                 if (digits[i] != '0') {

//                     char temp = digits[0];
//                     digits[0] = digits[i];
//                     digits[i] = temp;

//                     break;
//                 }
//             }
//         }

//         String result = new String(digits);

//         System.out.println("Smallest number: " + result);

//         sc.close();
//     }
// }
