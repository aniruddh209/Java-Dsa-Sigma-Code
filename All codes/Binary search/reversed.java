import java.util.Scanner;
public class reversed{
    public static void main(String[] args) {
        int[] arr = {6,5,4,3,2,1};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a target=");
        int target = sc.nextInt();
        int finded = binarysearchrev(arr, target);
        System.out.println(finded);
    }
    static int binarysearchrev(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                end = mid - 1;
            } else {
                start = mid+1; 
            }
        }
        return -1;
    }
    }
