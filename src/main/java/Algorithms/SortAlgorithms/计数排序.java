package Algorithms.SortAlgorithms;


//计数排序只适用于大于等于0的元素
public class 计数排序 {
    public int[] countingSort(int[] arr){
        //首先找到数组中的最大值
        int maxValue = arr[0];
        for (int i = 1; i < arr.length; i++) {
            maxValue = Math.max(maxValue, arr[i]);
        }
        //创建一个计数数组，存储每个元素出现的次数
        int[] count = new int[maxValue + 1];
        for (int value : arr) {
            count[value]++;
        }
        //根据计数数组将元素排序
        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0){
                arr[index++] = i;
                count[i]--;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1};
        计数排序 countingSort = new 计数排序();
        arr = countingSort.countingSort(arr);
        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
