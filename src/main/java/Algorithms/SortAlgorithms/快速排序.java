package Algorithms.SortAlgorithms;

import java.util.Arrays;

public class 快速排序 {
    public int[] quickSort(int[] arr,int left,int right){
        //递归树一定要有退出条件
        if (left < right) {
            //获取分区索引
            int partitionIndex = partition(arr,left,right);
            //处理左右子树
            quickSort(arr,left,partitionIndex-1);
            quickSort(arr,partitionIndex+1,right);
        }
        return arr;
    }

    // 分区操作,返回分区索引，分区索引以left为基准
    public int partition(int[] arr, int left, int right){
        //获取基准元素
        int pivot = arr[left];
        //分治排序
        int i = left + 1;
        int j = right;
        while(i<=j){
            if (arr[i] > pivot && arr[j] <= pivot){
                swap(arr,i++,j--);
            }else if (arr[i] <= pivot && arr[j] <= pivot){
                i++;
            }else if (arr[i] > pivot && arr[j] > pivot){
                j--;
            }else{
                i++;
                j--;
            }
        }
        //让基准值归位，此时基准值已经被排好
        swap(arr,left,j);
        //返回基准值索引
        return j;
    }

    //元素交换
    public void swap(int[] arr, int left, int right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {3,6,8,10,0,2,1};
        快速排序 a = new 快速排序();
        int left = 0;
        int right = arr.length - 1;
        System.out.println(Arrays.toString(a.quickSort(arr,left,right)));
    }
}
