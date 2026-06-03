package Algorithms.LeetCodeHot100.二分查找;

import java.util.Arrays;

public class 在排序数组中查找元素的第一个和最后一个位置 {
    public int[] searchRange(int[] nums, int target) {
        int[] res = {-1,-1};
        if (nums == null || nums.length == 0) {return res;}
        int left = 0;
        int right = nums.length - 1;

        //找左边界
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target){
                left = mid + 1;
            }
            if (nums[mid] >= target){
                right = mid;
            }
        }
        if (nums[left] != target){return res;}
        res[0] = left;

        //找右边界
        right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left + 1) / 2;
            if (nums[mid] <= target){
                left = mid;
            }
            if (nums[mid] > target){
                right = mid - 1;
            }
        }
        res[1] = right;
        return res;
    }

    public static void main(String[] args) {
        在排序数组中查找元素的第一个和最后一个位置 a = new 在排序数组中查找元素的第一个和最后一个位置();
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        String res = Arrays.toString(a.searchRange(nums, target));
        System.out.println(res);
    }
}
