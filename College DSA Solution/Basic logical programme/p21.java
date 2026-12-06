import java.util.Scanner;

public class p21 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String symbols = "0123456789ABCDEF";
        String hex = "";

        if (n == 0) {
            hex = "0";
        }

        while (n > 0) {
            int remainder = n % 16;

            hex = symbols.charAt(remainder) + hex;

            n = n / 16;
        }

        System.out.println("Hexadecimal: " + hex);

        sc.close();
    }
}




// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter hexadecimal number: ");
//         String hex = sc.next().toUpperCase();

//         int decimal = 0;

//         for (int i = 0; i < hex.length(); i++) {

//             char ch = hex.charAt(i);
//             int digit;

//             if (ch >= '0' && ch <= '9') {
//                 digit = ch - '0';
//             }
//             else if (ch >= 'A' && ch <= 'F') {
//                 digit = ch - 'A' + 10;
//             }
//             else {
//                 System.out.println("Invalid hexadecimal number");
//                 return;
//             }

//             decimal = decimal * 16 + digit;
//         }

//         System.out.println("Decimal: " + decimal);

//         sc.close();
//     }
// }