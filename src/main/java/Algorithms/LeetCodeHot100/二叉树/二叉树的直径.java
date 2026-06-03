package Algorithms.LeetCodeHot100.二叉树;

public class 二叉树的直径 {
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


    // 用成员变量记录最大直径（避免传参复杂）
    private int maxDiameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        maxDiameter = 0;
        calculateDepth(root); // 计算深度的同时更新最大直径
        return maxDiameter;
    }

    // 功能：返回当前节点为根的子树深度，同时更新以当前节点为根的直径
    private int calculateDepth(TreeNode node) {
        if (node == null) return 0;

        // 后序遍历：先算左右子树深度
        int leftDepth = calculateDepth(node.left);
        int rightDepth = calculateDepth(node.right);

        // 以当前节点为根的直径 = 左子树深度 + 右子树深度（原代码+1是因为算的是节点数，直径是边数）
        maxDiameter = Math.max(maxDiameter, leftDepth + rightDepth);

        // 返回当前子树的深度（当前节点+左右子树最大深度）
        return Math.max(leftDepth, rightDepth) + 1;
    }

}
