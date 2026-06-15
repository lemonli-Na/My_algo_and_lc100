package Algorithms.LeetCodeHot100.多维动态规划;

// 这他妈是中等题？？？
public class 编辑距离 {
  public int minDistance(String word1, String word2) {
    int n = word1.length();
    int m = word2.length();
    // 有一个字符串为空串
    if (n * m == 0) {
      return n + m;
    }
    // dp 数组
    int[][] dp = new int[n + 1][m + 1];
    // 边界状态初始化
    for (int i = 0; i < n + 1; i++) {
      dp[i][0] = i;
    }
    for (int j = 0; j < m + 1; j++) {
      dp[0][j] = j;
    }
    // 计算所有 dp 值
    for (int i = 1; i < n + 1; i++) {
      for (int j = 1; j < m + 1; j++) {
        //删除word1一个字符 或 添加word2一个字符
        int left = dp[i - 1][j] + 1;
        //删除word2一个字符 或 添加word1一个字符
        int down = dp[i][j - 1] + 1;
        //替换word1一个字符 或 替换word2一个字符
        int left_down = dp[i - 1][j - 1];
        //如果尾字母不同
        if (word1.charAt(i - 1) != word2.charAt(j - 1)) {
          //增加一步替换
          left_down += 1;
        }
        //如果尾字母相同
          dp[i][j] = Math.min(left, Math.min(down, left_down));
        
      }
    }
    return dp[n][m];
  }
}
