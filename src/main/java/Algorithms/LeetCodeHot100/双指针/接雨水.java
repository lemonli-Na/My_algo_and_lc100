package Algorithms.LeetCodeHot100.双指针;

public class 接雨水 {
    public int trap(int[] height) {
        if(height == null || height.length == 0){
            return 0;
        }
        int left = 0;
        int maxLeft = 0;
        int right = height.length - 1;
        int maxRight = 0;
        int result = 0;
        while(left < right){
            if(height[left] < height[right]){
                if(height[left] >= maxLeft){
                    maxLeft = height[left];
                }else{
                    result += maxLeft - height[left];
                }
                left++;
            }else{
                if(height[right] >= maxRight){
                    maxRight = height[right];
                }else{
                    result += maxRight - height[right];
                }
                right--;
            }
        }
        return result;
    }
}
