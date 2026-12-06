import java.util.Scanner;
public class arraysearch{
    public static void main(String[]args){
        int[] arr={2,4,5,6,3};
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to find=");
        int target=sc.nextInt();
        int findindex=search(arr, target);
        System.out.println("Number find at index="+findindex);
    }
    static int search(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}