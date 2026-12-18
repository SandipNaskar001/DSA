public class MinSubarray {
    
    public static void main(String[] args) {
        int nums[]={2,3,1,2,4,3};
        int target=7;
        System.out.println(minSubArrayLen(target,nums));

    }
 public static  int minSubArrayLen(int target, int[] nums) {

    int left=0;
    int window=0;
    int minWindow=Integer.MAX_VALUE;
    int currsum=0;

    for(int right=0;right<nums.length;right++){

        currsum= currsum+nums[right];
        while (currsum>=target) {
            window=right-left+1;
            if(minWindow>window){
                minWindow=window;
            }
            currsum=currsum-nums[left];
            left++;
        }
    }
    return  minWindow==Integer.MAX_VALUE?0:minWindow;
 }

}
