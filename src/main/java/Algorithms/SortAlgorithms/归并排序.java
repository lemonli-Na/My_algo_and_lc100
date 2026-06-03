package Algorithms.SortAlgorithms;

import java.util.Arrays;

public class 归并排序 {
    public int[] mergeSort(int[] arr){
        // 基准情况（Base Case）：如果数组长度小于等于 1，它已经是有序的了
        if (arr.length <= 1) {
            return arr;
        }

        // 找到中间位置
        int middle = arr.length / 2;

        // 递归地拆分左半部分和右半部分
        // 使用 Arrays.copyOfRange 方便地提取子数组,但是这个方法会在底层创建很多新数组空间复杂度很高
        int[] leftArray = mergeSort(Arrays.copyOfRange(arr, 0, middle));
        int[] rightArray = mergeSort(Arrays.copyOfRange(arr, middle, arr.length));

        // 将两个有序的子数组合并成一个
        return mergeTwoArrays(leftArray, rightArray);
    }


    //合并两个有序数组
    public int[] mergeTwoArrays(int[] left, int[] right){
        int[] result = new int[left.length + right.length];
        int leftIndex = 0, rightIndex = 0, resultIndex = 0;
        while (leftIndex < left.length && rightIndex < right.length){
            if (left[leftIndex] <= right[rightIndex]){
                result[resultIndex++] = left[leftIndex++];
            }else{
                result[resultIndex++] = right[rightIndex++];
            }
        }
        while (leftIndex < left.length){
            result[resultIndex++] = left[leftIndex++];
        }
        while (rightIndex < right.length){
            result[resultIndex++] = right[rightIndex++];
        }
        return result;
    }


    public static void main(String[] args) {
        int[] arr = {3,6,8,10,0,2,1};
        归并排序 a = new 归并排序();
        System.out.println(Arrays.toString(a.mergeSort(arr)));
    }
}
