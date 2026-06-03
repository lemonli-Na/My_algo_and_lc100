package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class N皇后 {
    List<List<String>> res = new ArrayList<>();
    HashSet<Integer> cols;
    HashSet<Integer> mainDig;
    HashSet<Integer> antiDig;

    public List<List<String>> solveNQueens(int n) {
        cols = new HashSet<>();
        mainDig = new HashSet<>();
        antiDig = new HashSet<>();
        int[][] board = new int[n][n];
        backtrack(board, 0,  n);
        return res;
    }

    //回溯逻辑
    public void backtrack(int[][] board, int row, int n) {
        if (row == n){
            arrToList(board);
            return;
        }
        for (int col = 0; col < n; col++){
            if (cols.contains(col) || mainDig.contains(row - col) || antiDig.contains(row + col)){
                continue;
            }
            board[row][col] = 1;
            cols.add(col);
            mainDig.add(row - col);
            antiDig.add(row + col);
            //递归
            backtrack(board, row + 1, n);
            //执行到这里都是 触发了return 或 函数执行完毕 进行回溯操作，将限制条件清零
            board[row][col] = 0;
            cols.remove(col);
            mainDig.remove(row - col);
            antiDig.remove(row + col);

        }
    }

    //将二维数组转化为字符串列表
    public void arrToList(int[][] board){
        List<String> r = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            StringBuilder s = new StringBuilder();
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 1){
                    s.append("Q");
                }else{
                    s.append(".");
                }
            }
            r.add(s.toString());
        }
        res.add(r);
    }

    public static void main(String[] args){
        N皇后 a = new N皇后();
        System.out.println(a.solveNQueens(4).toString());
    }
}
