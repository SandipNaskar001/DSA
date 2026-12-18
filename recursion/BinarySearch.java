public class BinarySearch {
    public static int binarySearch(int arr[], int target, int srt, int end) {
        
        if (end >= srt) {
            int mid = srt + (end - srt) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                return binarySearch(arr, target,  mid +1,target);
            }

            return binarySearch(arr, target, srt,mid-1);
        }

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 10 };
        int target = 6;
        int result=binarySearch(arr, target, 0, arr.length-1);
        if(result==-1){
            System.out.println("element not present");
        }else{
            System.out.println("element present");
        }
        
    }
}
