package Algorithms.LeetCodeHot100.二叉树;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 这是一个BFS算法，广度优先搜索的经典题目，考虑使用队列来实现
 */
public class 二叉树的层序遍历 {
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


    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        if (root == null) {
            return result;
        }
        queue.offer(root);
        //记录队列内元素个数
        int count = 1;
        while (!queue.isEmpty()) {
            int size = count;
            //创建一个列表记录每一层的元素
            List<Integer> floor = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                //逐个弹出队列中的元素
                TreeNode cur = queue.poll();
                count--;
                //首先将元素添加到列表
                if (cur != null && cur.left != null && cur.right != null) {
                    floor.add(cur.val);
                    //然后将元素左孩子和右孩子入队
                    queue.offer(cur.left);
                    count++;
                    queue.offer(cur.right);
                    count++;
                }
            }
            if (!floor.isEmpty()) {
                result.add(floor);
            }

        }
        return result;
    }
}
