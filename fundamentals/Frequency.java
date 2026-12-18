package fundamentals;

public class Frequency {
    public static void main(String[] args) {

        int arr[] = { 2, 3, 2, 4, 5, 5, 3, 1 };
        boolean visitedArr[] = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (visitedArr[i]) {
                continue;
            }
            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visitedArr[j] = true;
                }
            }
            System.out.println(arr[i]+" "+count);
        }
    }
}