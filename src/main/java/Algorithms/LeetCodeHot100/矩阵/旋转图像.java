package Algorithms.LeetCodeHot100.矩阵;

import java.util.Arrays;

//这是一个矩阵转置算法
//给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。
//你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。
public class 旋转图像 {
    public void rotate(int[][] matrix) {
        //先转置矩阵
        for(int i = 0; i < matrix.length; i++){
            for(int j = i + 1; j < matrix[0].length; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        //每一行反转
        for (int[] arr : matrix) {
            reverse(arr);
        }
    }

    public int[] reverse(int[] arr){
        int left = 0;
        int right = arr.length - 1;
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }

    public static void main(String[] args) {
        旋转图像 a = new 旋转图像();
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        a.rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
