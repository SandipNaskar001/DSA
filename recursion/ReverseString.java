import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
        String original="Laure";
        char charArr[]=original.toCharArray();
        System.out.println("original"+ Arrays.toString(charArr));

    reverse(charArr,0,charArr.length-1);
       
        System.out.println("reversed"+ Arrays.toString(charArr));
    }
    public static void reverse(char[] arr,int left,int right){
        if(left>right){
            return ;
        }
        char temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;

       reverse(arr, left+1, right-1);
    }
}
