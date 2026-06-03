package Algorithms.LeetCodeHot100.矩阵;

import java.util.ArrayList;
import java.util.List;
/*
输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
输出：[1,2,3,6,9,8,7,4,5]
*/
public class 螺旋矩阵 {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        //模拟元素的螺旋遍历
        int rowLength = matrix.length;
        int colLength = matrix[0].length;
        int left = 0;
        int right = colLength - 1;
        int up = 0;
        int down = rowLength - 1;
        //元素向左遍历
        while(list.size() < rowLength * colLength) {
            //向右
            for (int i = left; i <= right; i++){
                if(list.size() >= rowLength * colLength){
                    return list;
                }
                list.add(matrix[up][i]);
            }
            up++;
            //向下
            for (int i = up; i <= down; i++){
                if(list.size() >= rowLength * colLength){
                    return list;
                }
                list.add(matrix[i][right]);
            }
            right--;
            //向右
            for (int i = right; i >= left; i--){
                if(list.size() >= rowLength * colLength){
                    return list;
                }
                list.add(matrix[down][i]);
            }
            down--;
            //向上
            for (int i = down; i >= up; i--){
                if(list.size() >= rowLength * colLength){
                    return list;
                }
                list.add(matrix[i][left]);
            }
            left++;
        }
        return list;
    }
}
