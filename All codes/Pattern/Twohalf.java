// *
// **
// ***
// ****
// *****
// ****
// ***
// **
// *

public class Twohalf {

    public static void main(String[] args) {
        int n = 5;
        for (int row = 0; row < 2 * n; row++) {
            int totalcol = row > n ? 2 * n - row : row;
            for (int col = 0; col <totalcol; col++) {
                System.out.print("* ");
            }
            System.out.println("");
        }
        // for(int row=0;row<n-1;row++){
        //     for(int col=n-1;col>row;col--){
        //         System.out.print("* ");
        //     }
        //     System.out.println("");
        // }
    }
}
