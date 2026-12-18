
class DuplicateArray {
    public static int[] duplicateFind(int arr[]){
            int temp[]=new int[arr.length];
            int j=0;
            for (int i=0;i<arr.length-1;i++)
            {
                if(arr[i]!=arr[i+1])
                {
                    temp[j]=arr[i];
                    j++;
                }
            }
            temp[j]=arr[arr.length-1];
            j++;

            int res[]=new int[j];

            for (int i=0;i<j;i++){
                res[i]=temp[i];
            }

        return res;
    }
    public static void printCode(int arr[]){
  
        for(int i=0;i<arr.length;i++){
            System.out.println( arr[i]);
        }
        
    }
}

public class Duplicate {
    public static void main(String[] args) {

        int arr[] = { 1, 1, 2, 3, 3, 4, 5, 6, 7, };
        System.out.println("Duplicate Array");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("after remove duplicate");
        int ans[]=DuplicateArray.duplicateFind(arr);
        DuplicateArray.printCode(ans);
    }
}
