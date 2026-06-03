package Algorithms.LeetCodeHot100.矩阵;

public class 搜索二维矩阵2 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[row].length-1;
        if(matrix[row][col] == target){
            return true;
        }
        while(row < matrix.length && col < matrix[0].length){
            if(matrix[row][col] == target){
                return true;
            }
            if(matrix[row][col] > target){
                col--;
                if (col < 0){
                    return false;
                }
            }
            if(matrix[row][col] < target){
                row++;
                if (row > matrix.length - 1){
                    return false;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        搜索二维矩阵2 test = new 搜索二维矩阵2();
        int[][] matrix = new int[][]{{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        int target = 5;
        System.out.println(test.searchMatrix(matrix,target));

    }
}
