
// 31.      4 4 4 4 4 4 4  
//          4 3 3 3 3 3 4   
//          4 3 2 2 2 3 4   
//          4 3 2 1 2 3 4   
//          4 3 2 2 2 3 4   
//          4 3 3 3 3 3 4   
//          4 4 4 4 4 4 4   
public class numlogic {

    public static void main(String[] args) {
        int n = 4;
        for (int row = 0; row < 2 * n - 1; row++) {//odd*odd matrix we need to made
            for (int col = 0; col < 2 * n - 1; col++) {
                int min = Math.min(row, col);
                min = Math.min(min, (2 * n - 2) - row);//
                min = Math.min(min, (2 * n - 2) - col);
                System.out.print(n - min + " ");
            }
            System.out.println();
        }

    }
}
