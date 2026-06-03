package Algorithms.SortAlgorithms;

import java.util.Arrays;

//希尔排序是对插入排序的优化方案
public class 希尔排序 {
    public int[] shellSort(int[] arr) {
        int length = arr.length;
        int temp;
        for (int step = length / 2; step >= 1; step /= 2) {
            for (int i = step; i < length; i++) {
                temp = arr[i];
                int j = i - step;
                //插入排序过程
                while (j >= 0 && arr[j] > temp) {
                    arr[j + step] = arr[j];
                    j -= step;
                }
                arr[j + step] = temp;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        希尔排序 a = new 希尔排序();
        System.out.println(Arrays.toString(a.shellSort(arr)));
    }
}
