public class ceilingofnumber{
    public static void main(String[]args){
        int arr[]={1,2,3,4,6,7,8};
        int target=4;
        int num=ceailingofnum(arr, target);
        System.out.print(num);
    }

    static int ceailingofnum(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target<arr[mid]){
                end=mid-1;
            }
            else if(target>arr[mid]){
                start=mid+1;
            }
            else{
                return arr[mid];
            }
        }
        return arr[start];
    }
}