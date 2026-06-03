package Algorithms.SortAlgorithms;

import java.util.Arrays;

public class 选择排序 {
    public int[] selectionSort(int[] arr){
        for (int i = 0; i < arr.length - 1; i++){
            //定义最小值索引
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++){
                if (arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            if (minIndex != i){
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};
        选择排序 a = new 选择排序();
        System.out.println(Arrays.toString(a.selectionSort(arr)));
    }
}
