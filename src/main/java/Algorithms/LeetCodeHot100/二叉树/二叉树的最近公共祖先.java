package Algorithms.LeetCodeHot100.二叉树;

public class 二叉树的最近公共祖先 {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }



    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //递归函数先想返回条件,当结点遍历到目标值或者遍历到叶子节点都要返回
        if(root == null ||  root == p || root == q) {
            return root;
        }
        //下面函数的思想就是，先找左再找右
        TreeNode left = lowestCommonAncestor(root.left,p,q);
        TreeNode right = lowestCommonAncestor(root.right,p,q);
        //左子树没有就返回上级结点找右子树
        if (left == null){
            return right;
        }
        //右子树没有就返回数上级结点找左子树
        if (right == null){
            return left;
        }
        //最后返回的一定是左子树和右子树中都存在目标值的，当然如果都不存在就返回null就好了
        return root;
    }
}
