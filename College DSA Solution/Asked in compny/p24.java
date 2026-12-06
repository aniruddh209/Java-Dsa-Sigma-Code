
import java.util.Scanner;

public class p24 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (+, -, *, /): ");
        char op = sc.next().charAt(0);

        switch (op) {

            case '+':
                System.out.println("Answer: " + (a + b));
                break;

            case '-':
                System.out.println("Answer: " + (a - b));
                break;

            case '*':
                System.out.println("Answer: " + (a * b));
                break;

            case '/':
                if (b != 0) {
                    System.out.println("Answer: " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid operation");
        }

        sc.close();
    }
}
