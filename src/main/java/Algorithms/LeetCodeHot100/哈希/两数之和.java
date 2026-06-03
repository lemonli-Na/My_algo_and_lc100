package Algorithms.LeetCodeHot100.哈希;

import java.util.HashMap;

public class 两数之和 {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> HashTable = new HashMap<>();
        int[] result = {0,0};
        for(int i = 0;i<nums.length;i++){
            if(HashTable.containsKey(target - nums[i])){
                result[0] = i;
                result[1] = HashTable.get(target - nums[i]);
            } else {
                HashTable.put(nums[i],i);
            }
        }
        return result;
    }

    public static void main(String[] args) {

    }
}
