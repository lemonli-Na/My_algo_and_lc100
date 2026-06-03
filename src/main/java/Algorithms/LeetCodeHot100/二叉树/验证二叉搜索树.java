package Algorithms.LeetCodeHot100.二叉树;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class 验证二叉搜索树 {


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


    public boolean isValidBST(TreeNode root) {
        Stack<TreeNode> stk = new Stack<>();
        List<Integer> res = new ArrayList<>();
        int pre = 0;
        int cur = 1;
        //中序遍历
        while (!stk.isEmpty() || root != null){
            while(root != null){
                stk.push(root);
                root = root.left;
            }
            root = stk.pop();
            res.add(root.val);
            root = root.right;
        }
        while(res.get(cur) != null){
            if (res.get(pre) < res.get(cur)){
                pre++;
                cur++;
            }else{
                return false;
            }
        }
        return true;
    }
}
