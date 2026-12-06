// 5 4 3 2 1 
// 5 4 3 2 
// 5 4 3 
// 5 4 
// 5 
public class Numdecending{
    public static void main(String[]args){
        int n=5;
        for(int row=1;row<=n;row++){
            for(int col=5;col>=row;col--){
                System.out.print(col+" ");
            }
            System.out.println("");
        }
    }
}
