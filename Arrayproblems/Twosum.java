package Arrayproblems;
// brute forse two sum arr 5 2 11 7 15 target 9 finding pair
public class Twosum {
    public static void main(String[] args) {
        int arr[]={5,2,11,7,15};
        int target=9;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("The pair "+arr[i] +","+ arr[j]);
                }
               
            }
        }
    }
}
