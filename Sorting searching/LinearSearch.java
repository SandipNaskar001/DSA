
public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 2, 6, 5, 1 };
        int target = 0;
        int ans = linearSearch(arr, target);
        if (ans == -1) {
            System.out.println("element not found");
        } else {
            System.out.println("element found at pos " + ans);
        }
    }

    public static int linearSearch(int arr[], int target) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }

        }
        return -1;
    }
}
