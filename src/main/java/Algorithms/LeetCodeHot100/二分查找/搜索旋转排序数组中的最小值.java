package Algorithms.LeetCodeHot100.二分查找;

public class 搜索旋转排序数组中的最小值 {
    public int findMin(int[] nums) {

        if (nums == null || nums.length == 0) {
            return -1;
        }
        if (nums.length == 1) {
            return nums[0];
        }


        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[right] < nums[mid]) {

                left = mid + 1;
            } else {

                right = mid;
            }
        }

        return nums[left];
    }

}
