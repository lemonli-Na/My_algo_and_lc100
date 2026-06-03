package Algorithms.LeetCodeHot100.子串;

import java.util.HashMap;

/*
给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
子数组是数组中元素的连续非空序列。
示例 1：
输入：nums = [1,1,1], k = 2
输出：2
示例 2：
输入：nums = [1,2,3], k = 3
输出：2
*/
//前缀和推导
/*
假设nums = [a,b,c,d]  k  这些元素可能一样也可能不一样
前缀和：
sum1 = a
sum2 = a + b
sum3 = a + b + c
sum4 = a + b + c + d

sum1 - k = a - k
如果 a - k = 0 -> a = k
sum2 - k = a + b - k
如果 a + b - k = 0 -> a + b = k
如果 a + b - k = a -> b = k
sum3 - k = a + b + c - k
如果 a + b + c - k = 0 -> a + b + c = k
如果 a + b + c - k = a -> b + c = k
如果 a + b + c - k = a + b -> c = k
同理sum4
*/

public class 和为k的子数组 {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> Map = new HashMap<>();
        int sum = 0;
        int result = 0;
        Map.put(0, 1);
        for (int n : nums) {
            sum += n;
            if (Map.containsKey(sum - k)) {
                result += Map.get(sum - k);
            }
            Map.put(sum, Map.getOrDefault(sum, 0) + 1);
        }
        return result;
    }
}
