import java.util.Arrays;

/**
 * InsertionSort
 */
public class InsertionSort {

    public static void main(String[] args) {
        int arr[]={5,4,2,3,8,1};
        int ans[]=insertionSort(arr);
        System.out.println(Arrays.toString(ans));
    }
    public  static int[] insertionSort(int arr[]){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while (j>=0 && arr[j]>key) {
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        return arr;
    }
}