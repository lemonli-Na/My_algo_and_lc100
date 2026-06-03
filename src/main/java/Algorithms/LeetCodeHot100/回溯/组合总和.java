package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.List;

public class 组合总和 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backTrack(candidates,res,path,0,target);
        return res;
    }

    public void backTrack(int[] candidates,List<List<Integer>> res,List<Integer> path,int index,int target){
        //必要性探路，当我们尝试去填数发现这条路径不对，回溯
        if (index == candidates.length){
            return;
        }
        if (target == 0){
            res.add(new ArrayList<>(path));
            return;
        }
        //分支1：不重复选当前元素
        backTrack(candidates,res,path,index+1,target);
        //分支2：重复选当前元素
        if (target - candidates[index] >= 0){
            path.add(candidates[index]);
            target -= candidates[index];
            //回溯
            backTrack(candidates,res,path,index,target);
            //撤销
            path.remove(path.size()-1);
        }
    }

    public static void main(String[] args) {
        组合总和 a = new 组合总和();
        System.out.println(a.combinationSum(new int[]{2,3,6,7}, 7).toString());
    }
}
