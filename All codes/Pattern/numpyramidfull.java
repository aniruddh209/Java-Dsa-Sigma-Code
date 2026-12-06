// 17.      1
//         212
//        32123
//       4321234
//        32123
//         212
//          1
public class numpyramidfull{
    public static void main(String[] args) {
        int n = 5;
        for (int row = 1; row <=2*n; row++) {
            int totalCol=row<n?row:2*n-row;
            for (int col = 1; col <= n - totalCol; col++) {
                System.out.print("  ");
            }
            for (int col = totalCol; col > 0; col--) {
                System.out.print(col+" ");
            }
            for(int col=2;col<=totalCol;col++){
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}