package Algorithms.LeetCodeHot100.二叉树;


import java.util.HashMap;

public class 路径总和3 {


    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }


    int result = 0;
    int prefixSum = 0;
    HashMap<Integer,Integer> map = new HashMap<>();

    public int pathSum(TreeNode root, int targetSum) {
        map.put(0,1);
        dfs(root,targetSum);
        return result;
    }

    public void dfs(TreeNode root, int targetSum) {
        if (root == null) {
            return;
        }
        prefixSum += root.val;
        if (map.containsKey(prefixSum - targetSum)) {
            result += map.get(prefixSum - targetSum);
        }
        map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        dfs(root.left,targetSum);
        dfs(root.right,targetSum);
        map.put(prefixSum,map.getOrDefault(prefixSum,0)-1);
        prefixSum -= root.val;
    }
}
