package Algorithms.SortAlgorithms;

import java.util.Arrays;

public class 插入排序 {
    public int[] insertionSort(int[] arr){
        //我们假设第一个元素已经被排好
        //于是我们取出第二个元素开始排序
        for (int i = 1; i < arr.length; i++) {
            // 记录要插入的数据
            int tmp = arr[i];

            // 从已经排序的序列最右边的开始比较，找到比其小的数
            int j = i;
            while (j > 0 && tmp < arr[j - 1]) {
                arr[j] = arr[j - 1];
                j--;
            }

            // 存在比其小的数，插入
            if (j != i) {
                arr[j] = tmp;
            }

        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 4, 6, 1, 3};
        插入排序 a = new 插入排序();
        System.out.println(Arrays.toString(a.insertionSort(arr)));
    }
}
