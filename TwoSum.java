// Input: nums = [2,7,11,15], target = 9
// Output: [0,1]
// Explanation:
// The sum of nums[0] and nums[1] is 2 + 7 = 9, which equals the target.
// 
//  Therefore, the indices [0, 1] are returned.
public class TwoSum {

    public static int[] twoSum(int[] numbers, int target) {
       int left=0;
       int right= numbers.length-1;
       while (left<right) {
        int sum= numbers[left]+numbers[right];
        if(sum==target){
            return new int[] {left,right};
        }
        else if(sum<target){
            left++;
        }else{
            right--;
        }
       }
       return new int[] {-1,-1};

    }

    public static void main(String[] args) {

        int[] numbers = { 2, 7, 11, 15 };
        int target = 9;

        int[] result = twoSum(numbers, target);

        System.out.println("Answer: [" + result[0] + ", " + result[1] + "]");
    }
}
