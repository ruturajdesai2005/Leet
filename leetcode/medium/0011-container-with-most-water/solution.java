class Solution {
    public int maxArea(int[] height) {
        
        int left = 0 ;
        int right = height.length-1;
        int maxWater = 0;

        while(left <= right){
            int hit = Math.min(height[left],height[right]);
            int width = right - left ;
            int currWater = hit * width ;

            maxWater = Math.max(currWater , maxWater);

            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }

        }

    return maxWater;
    }
}