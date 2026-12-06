
import java.util.Scanner;
public class p29 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter row=");
        int n=sc.nextInt();
        int size=2*n-1;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(i==0||i==size-1||j==size-1-i||j==i){
                    System.out.print("*  ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}
