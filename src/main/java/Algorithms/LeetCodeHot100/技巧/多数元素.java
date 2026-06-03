package Algorithms.LeetCodeHot100.技巧;

import java.util.Arrays;

public class 多数元素 {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }
}
