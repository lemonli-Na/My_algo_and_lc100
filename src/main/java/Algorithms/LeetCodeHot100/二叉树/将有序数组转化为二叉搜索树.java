package Algorithms.LeetCodeHot100.二叉树;

public class 将有序数组转化为二叉搜索树 {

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


    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null){
            return null;
        }
        return findNode(nums, 0 , nums.length - 1);


    }

    public TreeNode findNode(int[] nums,int start,int end){
        int mid = (end - start)/2;
        TreeNode root = new TreeNode(nums[mid]);
        if (mid < 0){
            return null;
        }
        root.left = findNode(nums,start,mid);
        root.right = findNode(nums,mid,end);
        return root;
    }



}
