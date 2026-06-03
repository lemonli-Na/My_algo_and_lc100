package Algorithms.LeetCodeHot100.图论;

public class 岛屿数量 {
    public int numIslands(char[][] grid) {
        int count = 0;
        //遍历整个地图
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid, int row, int col) {
        int nrow = grid.length;
        int ncol = grid[0].length;
        //递归退出条件，索引越界或者遇到水域
        if (row < 0 || col < 0 || row >= nrow || col >= ncol) {
            return;
        }
        if (grid[row][col] == '0') {
            return;
        }
        //标记已经走过的陆地
        grid[row][col] = '0';

        //递归遍历
        dfs(grid,row,col+1);
        dfs(grid,row,col-1);
        dfs(grid,row+1,col);
        dfs(grid,row-1,col);
    }
}
