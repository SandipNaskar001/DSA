import java.util.*;

class Reverse {
    // Helper method to reverse a portion of the array
    public static void rev(int arr[], int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    // Rotate Right by k steps
    public static void rotate(int arr[], int k) {
        int n = arr.length;
        if (n == 0) return;

        k = k % n; 
        if (k < 0) k += n; // Handle negative k for left rotation support

        // Step 1: Reverse whole array
        rev(arr, 0, n - 1);

        // Step 2: Reverse first k elements
        rev(arr, 0, k - 1);

        // Step 3: Reverse remaining elements
        rev(arr, k, n - 1);
    }

    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); // New line at the end
    }
}

public class Rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1, 2, 3, 4, 5};

        System.out.println("Original Array: " + Arrays.toString(arr));
        System.out.print("Enter k (rotation steps): ");
        
        if (sc.hasNextInt()) {
            int k = sc.nextInt();
            Reverse.rotate(arr, k);
            System.out.print("Rotated Array: ");
            Reverse.printarr(arr);
        } else {
            System.out.println("Invalid input. Please enter an integer.");
        }
        
        sc.close();
    }
}