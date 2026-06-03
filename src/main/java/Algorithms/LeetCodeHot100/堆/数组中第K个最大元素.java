package Algorithms.LeetCodeHot100.堆;

import java.util.Arrays;

public class 数组中第K个最大元素 {
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int[] heapNum = buildHeap(nums);
        for (int i = n - 1; i >= n - k + 1; i--) {
            swap(heapNum, 0, i);
            siftDown(heapNum, 0, i);
        }

        // 3. 此时第 K 大的元素就在堆顶
        return heapNum[0];
    }
    public int[] buildHeap(int[] nums){
        for (int i = (nums.length - 2) / 2; i >= 0; i--) {
            siftDown(nums, i, nums.length);
        }
        return nums;
    }
    public void siftDown(int[] nums, int i, int heapSize){
        while(2*i + 1 < heapSize){
            int large = i;
            int left = 2*i+1;
            int right = 2*i+2;
            if (left < heapSize && nums[left] > nums[large]){
                large = left;
            }
            if (right < heapSize && nums[right] > nums[large]){
                large = right;
            }
            if (large == i){
                break;
            }
            swap(nums, i, large);
            i = large;
        }
    }
    public void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        数组中第K个最大元素 test = new 数组中第K个最大元素();
        int[] nums = {3,2,3,1,2,4,5,5,6};
        int k = 2;
        System.out.println(test.findKthLargest(nums, k));
    }
}