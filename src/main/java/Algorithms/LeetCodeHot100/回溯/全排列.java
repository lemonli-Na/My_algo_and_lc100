package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.List;

public class 全排列 {
    public List<List<Integer>> permute(int[] nums) {
        //结果集
        List<List<Integer>> res = new ArrayList<>();
        //标记数组，用于标记哪些数字已经被使用
        boolean[] visited = new boolean[nums.length];
        //记录当前的排列结果
        List<Integer> path = new ArrayList<>();

        backtrack(res, path, visited, nums);
        return res;
    }

    public void backtrack(List<List<Integer>> res, List<Integer> interRes, boolean[] visited, int[] nums){
        //递归结束条件
        if (interRes.size() == nums.length) {
            res.add(new ArrayList<>(interRes));
        }
        //开始填数
        for(int i = 0; i < nums.length; i++){
            if (visited[i]){
                continue;
            }else{
                //填数，标记
                interRes.add(nums[i]);
                visited[i] = true;

                //递归
                backtrack(res, interRes, visited, nums);

                //回溯，撤销
                interRes.remove(interRes.size()-1);
                visited[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        全排列 test = new 全排列();
        int[] nums = new int[]{1,2,3};
        System.out.println(test.permute(nums));
    }
}
