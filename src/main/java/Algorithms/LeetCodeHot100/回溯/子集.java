package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.List;

public class 子集 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        // 首先添加一个空集
        ans.add(new ArrayList<Integer>());

        // 遍历数组中的每一个数字
        for (int num : nums) {
            // 获取当前结果集中已有的子集数量
            int size = ans.size();
            // 遍历当前已有的每一个子集，复制它并加上新数字
            for (int i = 0; i < size; i++) {
                // 1. 拷贝原有子集
                List<Integer> newSubset = new ArrayList<>(ans.get(i));
                // 2. 将当前数字加入新子集
                newSubset.add(num);
                // 3. 将新生成的子集存入结果
                ans.add(newSubset);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        子集 s = new 子集();
        int[] nums = {1, 2, 3};
        System.out.println(s.subsets(nums));
    }
}
