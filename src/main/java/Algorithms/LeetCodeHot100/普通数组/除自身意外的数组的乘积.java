package Algorithms.LeetCodeHot100.普通数组;

import java.util.Arrays;
/*
[1,2,3,4]
[1,1,2,6]
[24,12,4,1]
 */
public class 除自身意外的数组的乘积 {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        answer[0] = 1;
        int temp = 1;
        //将数组的前缀积加入answer中;
        for(int i = 0; i < nums.length - 1; i++){
            answer[i+1] = answer[i]*nums[i];
        }
        for (int i = nums.length - 1; i > 0; i--){
            answer[i] *= temp;
            temp *= nums[i];
        }
        answer[0] *= temp;
        return answer;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,4};
        除自身意外的数组的乘积 solution = new 除自身意外的数组的乘积();
        System.out.println(Arrays.toString(solution.productExceptSelf(nums)));
    }
}
