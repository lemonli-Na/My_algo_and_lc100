package Algorithms.LeetCodeHot100.图论;

import java.util.LinkedList;
import java.util.Queue;

public class 腐烂的橘子 {
    //坐标类，方便入队
     static class coordinate{
         int row;
         int col;
         coordinate(int row,int col){
             this.row=row;
             this.col=col;
         }
     }

    public int orangesRotting(int[][] grid) {
        //记录新鲜的橘子数
        int freshCount = 0;
        //记录感染的时间
        int minute = 0;
        //BFS维护队列
        Queue<coordinate> queue = new LinkedList<>();

        //首先找到所有初始已经腐烂的橘子的位置和所有新鲜的橘子数
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    queue.add(new coordinate(i,j));
                }
                if (grid[i][j] == 1) {
                    freshCount++;
                }
            }
        }

        //BFS搜索
        while (!queue.isEmpty() && freshCount > 0) {
            //这个很重要，每次更新队列需要上一个状态的队列中所有元素都出队
            int l = queue.size();
            for (int i = 0; i < l; i++) {
                coordinate coordinate = queue.poll();
                if (coordinate == null) {
                    return 0;
                }

                //感染上下左右的新鲜橘子，参考二叉树的层序遍历
                int row = coordinate.row;
                int col = coordinate.col;
                if (row + 1 <= grid.length - 1 && grid[row + 1][col] == 1) {
                    queue.offer(new coordinate(row+1,col));
                    grid[row+1][col] = 2;
                    freshCount--;
                }
                if (row - 1 >= 0 && grid[row - 1][col] == 1) {
                    queue.offer(new coordinate(row-1,col));
                    grid[row-1][col] = 2;
                    freshCount--;
                }
                if (col + 1 <= grid[0].length - 1 && grid[row][col + 1] == 1) {
                    queue.offer(new coordinate(row,col+1));
                    grid[row][col+1] = 2;
                    freshCount--;
                }
                if (col - 1 >= 0 && grid[row][col - 1] == 1) {
                    queue.offer(new coordinate(row,col-1));
                    grid[row][col-1] = 2;
                    freshCount--;
                }
            }
            minute++;
        }
        if (freshCount == 0) {
            return minute;
        }else{
            return -1;
        }
    }
}
