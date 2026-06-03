package Algorithms.SortAlgorithms;

import java.util.Arrays;

public class 冒泡排序 {
    public int[] bubbleSort(int[] arr){
        if (arr == null || arr.length == 0){
            return arr;
        }
        for (int i = 1; i < arr.length; i++) {
            // 设定一个标记，若为true，则表示此次循环没有进行交换，也就是待排序列已经有序，排序已经完成。
            boolean flag = true;
            //循环控制使j < arr.length - i，为什么要 -i呢？
            //因为在交换相邻两项的过程中，最大值会一次被排好，因此我们就不需要遍历这个最大值了
            for (int j = 0; j < arr.length - i; j++) {
                //判断相邻的两项是否需要交换
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;

                    flag = false;
                }
            }

            if (flag) {
                break;
            }
        }
        return arr;
    }

    public static void main(String[] args){
        int[] arr = {5,3,8,4,6};
        冒泡排序 a = new 冒泡排序();
        System.out.println(Arrays.toString(a.bubbleSort(arr)));
    }
}
