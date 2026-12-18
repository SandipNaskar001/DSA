public class ArraySorted {

    public static boolean sorted(int arr[], int n) {
        if (n == 0 || n == 1) {
            return true;
        }

        return arr[n - 1] >= arr[n - 2] && sorted(arr, n - 1);
    }

    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        System.out.println(sorted(arr, arr.length));
    }
}
