package Algorithms.LeetCodeHot100.二叉树;

public class 对称二叉树 {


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


    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return mirrorSymmetric(root.left, root.right);
    }

    public boolean mirrorSymmetric(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }
        if (left.val == right.val && mirrorSymmetric(left.left, right.right) && mirrorSymmetric(right.left, left.right)) {
            return true;
        }
        return false;
    }

}
