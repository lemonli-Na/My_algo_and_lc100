package Algorithms.LeetCodeHot100.二叉树;

import java.util.Stack;

public class 从前序与中序遍历序列构造二叉树 {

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


    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length != inorder.length) {
            return null;
        }
        //前序遍历的第一个值一定是一颗树的根节点
        TreeNode root = new TreeNode(preorder[0]);
        //使用一个栈空间来存储我们遍历的结点---方便回溯
        Stack<TreeNode> stk = new Stack<>();
        stk.push(root);

        int inorderIdx = 0;
        //遍历前序遍历数组
        for (int preorderIdx = 1; preorderIdx < preorder.length; preorderIdx++) {
            int preorderVal = preorder[preorderIdx];
            int inorderVal = inorder[inorderIdx];
            TreeNode node = stk.peek();
            //入栈操作,如果遍历到了最左边的叶子结点，开始回溯
            if (node.val != inorderVal) {
                //建树
                node.left = new TreeNode(preorderVal);
                //入栈
                stk.push(node.left);
            } else {
                //这里需要弹出栈顶元素,这里由于栈不可以为空因此，栈中最后会保留根节点
                while (!stk.isEmpty() && stk.peek().val == inorder[inorderIdx]) {
                    node = stk.pop();
                    inorderIdx++;
                }
                node.right = new TreeNode(preorderVal);
                stk.push(node.right);
            }
        }
        return root;
    }

}
