
public class CircularArrayLoop {

    public static boolean circularArrayLoop(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            int slow = i;
            int fast = i;

            boolean forward = nums[i] > 0;

            while (true) {

                // Move slow one step

                slow = getNext(nums, slow, forward);
                // Check if slow is invalid

                if (slow == -1)
                    break;
                // Move fast one step
                fast = getNext(nums, fast, forward);

                // Check if fast is invalid
                if (fast == -1)
                    break;

                // Move fast another step

                fast = getNext(nums, fast, forward);
                // Check if fast is invalid
                if (fast == -1)
                    break;

                // Check if slow and fast meet
                if (slow == fast) {
                    return true;
                }
            }
        }

        return false;
    }

    public static int getNext(int[] nums, int current, boolean forward) {

        // Check direction
        if ((nums[current] > 0) != forward) {
            return -1;
        }
        int n = nums.length;
        // Calculate next index
        int next = ((nums[current] + current % n + n) % n);
        // Check single element cycle
        if (next == current) {
            return -1;
        }
        // Return next index
        return next;

    }

    public static void main(String[] args) {

        int[] nums = { -1, -2, -3, -4, -5, 6 };

        System.out.println(circularArrayLoop(nums));
    }
}
