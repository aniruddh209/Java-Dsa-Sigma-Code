
public class palindrom {

    public static void main(String[] args) {
        String str = "madam";
        boolean result=palindromoptimize(str);
        if(result){
            System.out.println("palindrome");
        }
        else{
            System.err.println("Not an palindrome");
        }
    }
    public static int palindrom(String str) {
        char[]str1=str.toCharArray();
        int start = 0;
        int end = str1.length - 1;

        while (start <= end) {
            if (str1[start] == str1[end]) {
                start++;
                end--;
            } else {
                return 0;
            }
        }
        return 1;
    }
    public static boolean palindromoptimize(String str){
        int start=0;
        int end=str.length()-1;
        while(start<end){
            if(str.charAt(start)==str.charAt(end)){
                return true;
            }
            start++;
            end--;
        }
        return false;
    }
}