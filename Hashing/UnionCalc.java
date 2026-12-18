import java.util.*;


public class UnionCalc {

    public static int union(int arr[],int arr2[]){
        HashSet <Integer> set=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        for(int j=0;j<arr2.length;j++)
        {
            set.add(arr2[j]);
        }

        return set.size();
    }

    public static void main(String[] args) {
        int arr[]={1,2,4,6};
        int arr2[]={2,3,7,6,8,4};
     

        System.out.println(union(arr, arr2));
    }
    
}
