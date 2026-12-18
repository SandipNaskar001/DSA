import java.util.*;

class Large{
    public void largeEl(int arr[]){
      
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("large element"+ arr[arr.length-2]);

}
}
public class secondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=5;
        int arr[]=new int[5];

      for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
      }
        Large lg=new Large();
        lg.largeEl(arr);
    }
}
