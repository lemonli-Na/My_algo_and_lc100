package Algorithms.LeetCodeHot100.二分查找;

public class 寻找两个有序数组的中位数 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        //nums1是较短的数组
        int l1 = nums1.length;
        int l2 = nums2.length;

        //定义分割点
        int splitPoint1,splitPoint2;

        //定义左数组的最大值和右数组的最小值
        int maxLeft1 = Integer.MIN_VALUE;
        int minRight1 = Integer.MAX_VALUE;
        int maxLeft2 = Integer.MIN_VALUE;
        int minRight2 = Integer.MAX_VALUE;

        //对较短的数组进行二分查找
        int left = 0;
        int right = l1;
        while(left <= right){
            //计算短数组nums1的分割点splitPoint1
            splitPoint1 = left + (right - left) / 2;
            //计算长数组nums2的分割点splitPoint2
            splitPoint2 = (l1 + l2 + 1) / 2 - splitPoint1;
            //为最值变量赋值
            maxLeft1 = (splitPoint1 == 0) ? Integer.MIN_VALUE : nums1[splitPoint1 - 1];
            minRight1 = (splitPoint1 == l1) ? Integer.MAX_VALUE : nums1[splitPoint1];
            maxLeft2 = (splitPoint2 == 0) ? Integer.MIN_VALUE : nums2[splitPoint2 - 1];
            minRight2 = (splitPoint2 == l2) ? Integer.MAX_VALUE : nums2[splitPoint2];
            //判断边界条件，需要让数组满足：
            //短的左数组最大值小于长的右数组最小值
            //短的右数组最小值大于长的左数组最大值
            if (maxLeft1 <= minRight2 && minRight1 >= maxLeft2){
                break;
            }else if (maxLeft1 > minRight2 && minRight1 >= maxLeft2) {
                right = splitPoint1 - 1;
            }else if (maxLeft1 <= minRight2 && maxLeft2 > minRight1) {
                left = splitPoint1 + 1;
            }else{
                return -1.0;
            }
        }
        int maxLeft = Math.max(maxLeft1,maxLeft2);
        int minRight = Math.min(minRight1,minRight2);
        if ((l1 + l2) % 2 == 0){
            return (maxLeft + minRight) / 2.0;
        }else{
            return maxLeft;
        }
    }

    public static void main(String[] args) {
        寻找两个有序数组的中位数 a = new 寻找两个有序数组的中位数();
        int[] nums1 = {1,3,4,9};
        int[] nums2 = {1,2,3,4,5,6,7,8,9};
        System.out.println(a.findMedianSortedArrays(nums1, nums2));
    }
}
