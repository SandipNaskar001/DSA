public class FindDuplicate {

    public static int findDuplicate(int[] arr) {

        int slow = arr[0];
        int fast = arr[0];

        // Phase 1: Find meeting point
        do {
            slow = arr[slow];        // move 1 step
            fast = arr[arr[fast]];   // move 2 steps
        } while (slow != fast);

        // Phase 2: Find duplicate
        slow = arr[0];

        while (slow != fast) {
            slow = arr[slow];   // move 1 step
            fast = arr[fast];   // move 1 step
        }

        return slow;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 2, 2};

        int duplicate = findDuplicate(arr);

        System.out.println("Duplicate = " + duplicate);
    }
}