package Algorithms.DynamicProgramming;

public class Knapsack0_1 {
  public int knapsack(int[] weights, int[] values, int capacity) {
    // 定义dp数组，dp[i][j]表示前i个物品在容量为j的情况下的最大价值
    int[][] dp = new int[weights.length + 1][capacity + 1];

    // 初始化第一行和第一列
    for (int i = 0; i <= weights.length; i++) {
      dp[i][0] = 0; // 容量为0时，最大价值为0
    }
    for (int j = 0; j <= capacity; j++) {
      dp[0][j] = 0; // 没有物品时，最大价值为0
    }

    // 填充dp数组
    for (int i = 1; i <= weights.length; i++) {
      for (int j = 1; j <= capacity; j++) {
        if (weights[i - 1] <= j) {
          dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - weights[i - 1]] + values[i - 1]);
        } else {
          dp[i][j] = dp[i - 1][j]; // 当前物品重量超过当前容量，不能选择该物品
        }
      }
    }

    return dp[weights.length][capacity]; // 返回最大价值
  }
}
