package Arrayproblems;

public class MissingArray {
    
    public static int[] MissingRepeatingNumbers(int arr[]){
        int n= arr.length;

        int hash[]=new int[n+1];
// frequency-|>

        for(int i=0;i<n;i++){
            hash[arr[i]]++;
        }

        int repeat=-1;
        int missing=-1;

        for(int i=1;i<=n;i++){
            if(hash[i]==2){
                repeat=i;
            }else if(hash[i]==0){
                missing=i;
            }
            if(repeat!=-1 && missing!=-1){
                break;
            }
        }
        return new int[]{repeat,missing};
    }

    public static void main(String[] args) {
        int arr[]={9,1,7,8,9,2,3,4,6};
        int ans[]=MissingRepeatingNumbers(arr);
        System.out.println(ans[0]+", "+ans[1]);   
    }
}
