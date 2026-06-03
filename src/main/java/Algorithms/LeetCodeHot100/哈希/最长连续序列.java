package Algorithms.LeetCodeHot100.哈希;

import java.util.HashMap;

public class 最长连续序列 {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Integer> HashTable = new HashMap<>();
        int result = 0;
        //先将所有的值加入哈希表
        for(int i = 0;i< nums.length;i++){
            if (HashTable.containsKey(nums[i])){
                continue;
            } else {
                HashTable.put(nums[i],i);
            }
        }

        //遍历哈希表
        //记录连续序列的起点位置
        int start = 0;
        for (int key : HashTable.keySet()){
            if (HashTable.containsKey(key-1)){
                continue;
            } else {
                start = key;
                //记录长度
                int n = 0;
                while (HashTable.containsKey(start+n)){
                    n++;
                }
                //更新结果
                result = Math.max(result,n);
            }
        }
        return result;
    }
}
