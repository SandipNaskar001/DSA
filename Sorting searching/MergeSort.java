import java.util.Arrays;

/**
 * MergeSort
 */
public class MergeSort {

    public static void mergeSort(int arr[], int temp[], int low, int high) {

        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        // divide
        mergeSort(arr, temp, low, mid);
        mergeSort(arr, temp, mid + 1, high);
        // conquer
        merge(arr, temp, low, mid, high);
    }

    public static void merge(int arr[], int temp[], int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
                k++;
            } else {
                temp[k] = arr[j];
                j++;
                k++;
            }
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }
        while (j <= right) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int p = 0; p <= right; p++) {
            arr[p] = temp[p];
        }
    }

    public static void main(String[] args) {
        int arr[] = { 8, 2, 1, 4, 9, 0, 6, 5 };
        int temp[] = new int[arr.length];
        System.out.println("array elements are " + Arrays.toString(arr));
        mergeSort(arr, temp, 0, arr.length - 1);
        System.out.println("Merge sort " + Arrays.toString(arr));

    }
}