package Algorithms.LeetCodeHot100.二分查找;

public class 搜索旋转排序数组 {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        if (nums == null || nums.length == 0) {
            return -1;
        }
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            //右侧无序，左侧有序
            if (nums[left] <= nums[mid]) {
                //目标元素在左侧有序的序列中
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;

                } else {
                    //目标元素在右侧无序的序列中
                    left = mid + 1;
                }
            } else
            //右侧有序，左侧无序
            {
                //目标元素在右侧有序的序列中
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;

                } else {
                    //目标元素在左侧无序的序列中
                    right = mid - 1;
                }
            }
        }
        return -1;
    }


}
