package Algorithms.LeetCodeHot100.二叉树;


public class 二叉树展开为链表 {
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


    public void flatten(TreeNode root) {
        //这个算法类似于纸牌接龙
        TreeNode curr = root;
        while (curr != null) {
            //如果左边有孩子
            if (curr.left != null) {
                TreeNode next = curr.left;
                TreeNode prev = next;
                //如果左树有右孩子，那么一直深入到最后一个右孩子
                while (prev.right != null) {
                    prev = prev.right;
                }
                //将跟结点的右孩子拼接到之前的最后一个右孩子上
                prev.right = curr.right;
                //将左树整体放到右侧
                curr.left = null;
                curr.right = next;
            }
            curr = curr.right;
        }
    }
}
