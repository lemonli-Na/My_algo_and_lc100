package Algorithms.SortAlgorithms;

import java.util.Arrays;

public class 堆排序 {
    public int[] HeapSort(int[] nums) {
        int n = nums.length;
        // 建堆---大顶堆
        for (int i = (n - 2) / 2; i >= 0; i--) {
            siftDown(nums, i, n);
        }
        // 排序
        for (int i = n - 1; i > 0; i--) {
            swap(nums, 0, i);       // 将当前最大的元素（索引0）换到数组末尾（索引i）
            siftDown(nums, 0, i);   // 重新调整堆顶，此时堆的有效大小变成了 i,因为最大的元素已经被排好了
        }
        return nums;
    }

    public void siftDown(int[] nums, int i, int heapSize) {
        while (2*i+1 < heapSize) {
            int large = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < heapSize && nums[left] > nums[large]) {
                large = left;
            }
            if (right < heapSize && nums[right] > nums[large]) {
                large = right;
            }
            if (large == i) {
                break;
            }

            swap(nums, i, large);
            i = large;

        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        堆排序 test = new 堆排序();
        int[] res = test.HeapSort(nums);
        System.out.println(Arrays.toString(res));
    }
}

