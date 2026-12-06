public class floor{
    public static void main(String[]args){
        int arr[]={1,2,3,4,6,8};
        int target=7;
        int num=floorofnum(arr, target);
        System.out.print(num);
    }

    static int floorofnum(int[] arr,int target){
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
        return arr[end];
    }
}