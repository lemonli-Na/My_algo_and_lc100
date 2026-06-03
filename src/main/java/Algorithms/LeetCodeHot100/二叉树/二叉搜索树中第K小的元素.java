package Algorithms.LeetCodeHot100.二叉树;

public class 二叉搜索树中第K小的元素 {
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


    int count = 0;
    int ans = 0;
    public int kthSmallest(TreeNode root, int k) {
        findKth(root, k);
        return ans;
    }

    public void findKth(TreeNode root, int k){
        if (root == null){
            return;
        }
        findKth(root.left, k);
        count++;
        if (count == k){
            ans = root.val;
            return;
        }
        findKth(root.right,k);
    }
}
