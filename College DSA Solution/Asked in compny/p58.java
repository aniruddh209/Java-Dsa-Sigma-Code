public class p58 {

    static String[] ones = {
        "", "One", "Two", "Three", "Four", "Five",
        "Six", "Seven", "Eight", "Nine"
    };

    static String[] teens = {
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    static String[] tens = {
        "", "", "Twenty", "Thirty", "Forty",
        "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    static String convert(int n) {
        if (n == 0) {
            return "";
        }

        if (n < 10) {
            return ones[n];
        }

        if (n < 20) {
            return teens[n - 10];
        }

        if (n < 100) {
            return tens[n / 10] + " " + ones[n % 10];
        }

        if (n < 1000) {
            return ones[n / 100] + " Hundred " + convert(n % 100);
        }

        return ones[n / 1000] + " Thousand " + convert(n % 1000);
    }

    public static void main(String[] args) {
        int n = 512;

        if (n < 1 || n > 9999) {
            System.out.println("Invalid Number");
        } else {
            System.out.println(convert(n).trim().replaceAll("\\s+", " "));
        }
    }
}