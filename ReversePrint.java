import java.util.*;
class Reverse{
    public static int[] rev(int arr[])
    {
        int i=arr.length-1;
        int j=0;
        int tem[]=new int[arr.length];
        while(i>=0)
        {
          tem[j++]=arr[i--];
        }
        
  return tem;
    }
    public static void printCode(int arr[]){
        System.out.println("reverse");
        for(int i=0;i<arr.length;i++){
            System.out.println( arr[i]);
        }
        
    }
}
public class ReversePrint {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
    
        System.out.println("Enter size");
        
        int size=sc.nextInt();
            int arr[]= new int[size];
            int ans[]= new int[size];
        System.out.println("Enter Array");
        for(int i=0;i<size;i++)
        {
            arr[i]=sc.nextInt();
        }
       
        ans=Reverse.rev(arr);
       
        Reverse.printCode(ans);
        System.out.println(arr.length);
       
     
sc.close();
    }

}
