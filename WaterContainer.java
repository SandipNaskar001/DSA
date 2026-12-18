public class WaterContainer {
  
  public static int maxArea(int[] height) {
   int left=0;
   int right=height.length-1;
   int maxarea=0;
   while(left<right){
    int width= right-left;
    int currheight= Math.min(height[left],height[right]);
    int currArea= width*currheight;
    maxarea=Math.max(maxarea,currArea);
    if(height[left]<height[right]){
      left++;
    }else{
      right--;
    }
   }

   return maxarea;
  }
  
  
  
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int result = maxArea(height);

        System.out.println("Maximum water area: " + result); // Output: 49
    }
}
