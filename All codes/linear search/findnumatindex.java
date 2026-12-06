import java.util.Scanner;

public class findnumatindex{
    public static void main(String[] args) {
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.print("Enter a number for index "+(i+1)+"=");
            arr[i]=sc.nextInt();
        }
         System.out.print("Enter a start=");
        int start=sc.nextInt();
        System.out.print("Enter last element=");
        int lst=sc.nextInt();
        System.out.print("Enter a target=");
        int target=sc.nextInt();
        search(arr, start, lst, target);
    }
    static void search(int arr[],int start,int lst,int target){
        for(int i=start;i<=lst;i++){
            if(arr[i]==target){
                System.out.println("Number find at index="+i);
            }
        }
    }
}