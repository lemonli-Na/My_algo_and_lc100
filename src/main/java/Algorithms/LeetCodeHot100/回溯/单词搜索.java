package Algorithms.LeetCodeHot100.回溯;

public class 单词搜索 {
    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
        boolean[][] visited = new boolean[row][col];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                boolean res = dfs(board,visited,i,j,word,0);
                if(res){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(char[][] board,boolean[][] visited,int i,int j,String word,int k){
        //其中k是一个匹配word字符位置的变量，意味匹配到word中第k个字符
        //递归退出条件
        if(board[i][j] != word.charAt(k)){
            return false;
        } 
        if(k == word.length() - 1){
            return true;
        }
        //走到这里，说明board[i][j] == word.charAt(k)
        visited[i][j] = true;

        //往右走
        if(j + 1 < board[0].length && !visited[i][j + 1] && dfs(board,visited,i,j+1,word,k+1)){
            //恢复路径
            visited[i][j] = false;
            //只有返回true 才能进入if语句恢复路径状态
            return true;
        }
        //往左走
        else if(j - 1 >= 0 && !visited[i][j - 1] && dfs(board,visited,i,j-1,word,k+1)){
            visited[i][j] = false;
            return true;
        }
        //往下走
        else if(i + 1 < board.length && !visited[i + 1][j] && dfs(board,visited,i+1,j,word,k+1)){
            visited[i][j] = false;
            return true;
        }
        //往上走
        else if(i - 1 >= 0 && !visited[i - 1][j] && dfs(board,visited,i-1,j,word,k+1)){
            visited[i][j] = false;
            return true;
        }
        //走到尽头了
        else{
            visited[i][j] = false;
            return false;
        }
    }
}
