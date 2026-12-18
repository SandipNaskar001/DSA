import java.util.Arrays;

public class Quicksort {
    public static void quickSort(int arr[], int left, int right) {
        if (left < right) {
            int pivotIndex = partition(arr, left, right);
            quickSort(arr, left, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, right);
        }
    }

    public static int partition(int arr[], int left, int right) {
        int pivot = arr[right];
        int index = left - 1;

        for (int j = left; j < arr.length - 1; j++) {
            if (arr[j] < pivot) {
                index++;
                int temp = arr[index];
                arr[index] = arr[j];
                arr[j] = temp;
            }
        }
        index++;
        int temp = arr[index];
        arr[index] = arr[right];
        arr[right] = temp;
        return index;
    }
    public static void main(String[] args) {
        int arr[]={8,2,1,4,6,9,7};
        
       quickSort(arr, 0, arr.length-1);
       System.out.println(Arrays.toString(arr));
    }

}
