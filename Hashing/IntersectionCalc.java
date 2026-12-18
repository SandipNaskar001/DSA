
import java.util.HashSet;

public class IntersectionCalc {

    public static int intersection(int arr[], int arr2[]) {

        HashSet<Integer> set = new HashSet<>();
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        for (int j = 0; j < arr2.length; j++) {
            if (set.contains(arr2[j])) {
                count++;
                set.remove(arr2[j]);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8 };
        int arr2[] = { 2, 3, 7, 6, 8, 4 };

        System.out.println(intersection(arr, arr2));
    }
}