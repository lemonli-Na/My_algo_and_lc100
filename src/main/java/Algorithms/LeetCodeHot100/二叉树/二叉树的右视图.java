package Algorithms.LeetCodeHot100.二叉树;

import java.util.*;

public class 二叉树的右视图 {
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


    public List<Integer> rightSideView(TreeNode root) {
        //使用广度优先搜索BFS，维护一个队列
        Queue<TreeNode> queue = new LinkedList<>();
        //结果列表
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        queue.add(root);
        res.add(root.val);
        //记录层的元素个数，每次循环完毕后
        while (!queue.isEmpty()) {
            int count = queue.size();
            for (int i = 0; i < count; i++) {
                TreeNode node = queue.poll();
                if (node == null){
                    continue;
                }
                if (node.right != null){
                    queue.add(node.right);
                }
                if (node.left != null){
                    queue.add(node.left);
                }
            }
            //每次遍历完一层后，加入新的一层，新的一层取队首元素作为结果
            if (queue.peek() != null) {
                res.add(queue.peek().val);
            }
        }
        return res;
    }
}
