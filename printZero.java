import java.util.*;

 class LogicZero {
    public static void sorted(int a[]){
     int n=a.length;
        int zero=0;
        for(int i=0;i<n;i++)
        {
            if(a[i]==0){
                zero++;
            }
        }
        for(int i=0;i<a.length;i++){
            if(i<zero){
                a[i]=0;
            }
            else{
                a[i]=1;
            }
        }

        
}
 public static void printCode(int arr[]){
        System.out.println("reverse");
        for(int i=0;i<arr.length;i++){
            System.out.println( arr[i]);
        }
        
    }

}
public class printZero {
  
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
   
        System.out.println("enter Your size of array");
      int n=sc.nextInt();
           int arr[]=new int[n];
        System.out.println("Enter your Array");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        LogicZero.printCode(arr);
        LogicZero.sorted(arr);
        System.out.println("aftersort");
        LogicZero.printCode(arr);
    }
}
