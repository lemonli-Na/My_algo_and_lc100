package Algorithms.LeetCodeHot100.子串;

/*
给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
返回 滑动窗口中的最大值 。

示例 1：
输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
输出：[3,3,5,5,6,7]
解释：
滑动窗口的位置                最大值
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7

示例 2：
输入：nums = [1], k = 1
输出：[1]
 */


//[-1,1,3] 判断出队元素是否是队首元素？不是
//[-3,-1,1,3] 判断出队元素是否是队首元素？是
//[-3,-1,1,5] 判断出队元素是否是队首元素？不是
//[-3,-1,1,3,5] 判断出队元素是否是队首元素？不是
//[-3,-1,1,3,5,6] 判断出队元素是否是队首元素？不是
//[-3,-1,1,3,5,6,7] 判断出队元素是否是队首元素？不是
import java.util.Deque;
import java.util.LinkedList;

public class 滑动窗口最大值 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }

        // 双端队列
        Deque<Integer> deque = new LinkedList<>();
        // 结果数组
        int[] result = new int[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            // 移除窗口左边已过期的索引
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // 保持队列单调递减
            while (!deque.isEmpty() && nums[i] >= nums[deque.peekLast()]) {
                deque.pollLast();
            }

            // 添加当前索引
            deque.offerLast(i);

            // 记录最大值
            // 这是需要排除形成第一个窗口之前的索引，保证队列中存在元素
            if (i - k + 1 >= 0) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1,3,-1,-3,5,3,6,7};
        int[] result = new 滑动窗口最大值().maxSlidingWindow(nums, 3);
        for (int i : result) {
            System.out.print(i + " ");
        }
    }
}

