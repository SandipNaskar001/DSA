class BubbleSort {
    public int[] sort(int arr[]) {

        for (int i = 0; i < arr.length; i++)

        {
            int flag=0;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=1;
                }
            }
            if(flag==0){
                break;
            }
        }
        return arr;
    }
    
    public int[] printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        return arr;
    }

}

public class Bubble {
    public static void main(String[] args) {
            int arr[]={6,5,32,3,1,2};
            int ans[]=new int[arr.length];
            BubbleSort bb= new BubbleSort();

            ans=bb.sort(arr);
            bb.printArray(ans);
    }
}
