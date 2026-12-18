import java.util.Scanner;

class Prefix{
    public static int[] prefixsums(int arr[],int n){

    for(int i=1;i<n;i++){

        arr[i]=arr[i-1]+arr[i];
    }

        return arr;
    }

    public static int[] printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        return arr;
    }
}

public class PrefixSum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
     
        System.out.println("enter size");
        int n=sc.nextInt();
           int arr[]=new int[n];
        System.out.println("enter array");
         for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ans[]=Prefix.prefixsums(arr, n);

        System.out.println("After prefix sum");
        Prefix.printArray(ans);

        sc.close();
    }
}
