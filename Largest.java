import java.util.*;



class LargeArr{
    public void findLarge(int arr[]){
        int max=arr[0];
        for(int i=1;i<arr.length;i++)

        {
            if(arr[i]>max){
                max=arr[i];
            }
        }

        System.out.println(max);
    }
}
public class Largest{
    public static void main(String[] args) {
     

        int arr[]={10,5,4,9,11,23};

        LargeArr lg=new LargeArr();

        lg.findLarge(arr);
       
        
    }
}