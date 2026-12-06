// *****
// ****
// ***
// **
// *

public class Stardecending {

    public static void main(String[] args) {
        int n = 5;
        for (int row = 0; row < n; row++) {
            for (int col= n; col>row; col--) {//col=0;col<n-row;col++
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
}
