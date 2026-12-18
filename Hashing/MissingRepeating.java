import java.util.*;

/**
 * MissingRepeating sum formula n(n+1)/2
 */

public class MissingRepeating {

    public static int[] findMissingAndRepeatedValues(int arr[][]) {

        HashSet<Integer> set = new HashSet<>();

        int n = arr.length;
        int totalnum = n * n;
        int actualSum = 0;
        int repeat = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int num = arr[i][j];
                actualSum += num;
                if (set.contains(num)) {
                    repeat = num;
                }
                set.add(num);
            }
        }
        int expectedSum = totalnum * (totalnum + 1) / 2;
        int missing = expectedSum - (actualSum - repeat);

        return new int[] { repeat, missing };
    }

    public static void main(String[] args) {
        int[][] grid = {
                { 9, 1, 7 },
                { 8, 9, 2 },
                { 3, 4, 6 }
        };

        int result[] = findMissingAndRepeatedValues(grid);
        System.out.println(result[0]);
        System.out.println(result[1]);
    }

}