package Algorithms.LeetCodeHot100.二分查找;

public class 搜索二维矩阵 {
    public boolean searchMatrix(int[][] matrix, int target) {
        // 从右上角开始搜索
        int row = 0;
        int col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0){
            if (matrix[row][col] == target){
                return true;
            }else if (matrix[row][col] > target){
                col--;
            }else {
                row++;
            }
        }
        return false;
    }
}
