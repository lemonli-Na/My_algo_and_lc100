package Algorithms.LeetCodeHot100.二叉树;

public class 二叉树的最大路径和 {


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

    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        getMaxPathSum(root);
        return maxSum;
    }

    public int getMaxPathSum(TreeNode root) {
        //叶子结点返回0
        if (root == null) {
            return 0;
        }
        //递归左右子树，返回正数
        int left = Math.max(getMaxPathSum(root.left), 0);
        int right = Math.max(getMaxPathSum(root.right), 0);
        //当前的最大路径为，左子树的最优路径+右子树的最优路径+当前结点
        int currPath = left + right + root.val;
        //更新最优路径
        maxSum = Math.max(currPath, maxSum);
        //返回当前结点的最大贡献
        return Math.max(getMaxPathSum(root.left), getMaxPathSum(root.right)) + root.val;
    }
}
