
import java.util.Scanner;

// 1
// 1 * 1
// 1 * 3 * 1
// 1 * 3 * 5 * 3 * 1

public class p28 {
    public static void main(String[] args) {

        int n;
        System.out.println("Enter nsize=");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(2*j-1);
                if(j<i){
                    System.out.print(" * ");
                }
            }
            for(int j=i;j>=1;j--){
                 System.out.print(" * "+(2*j-1));
            }
            System.out.println();
        }
    }
}
