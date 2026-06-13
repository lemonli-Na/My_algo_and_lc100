# 0-1背包问题

## 问题描述

有 N 件物品和一个容量是 V 的背包。每件物品只能使用一次。

第 i 件物品的重量是 vi，价值是 wi。

求：将哪些物品装入背包，可使这些物品的总体积不超过背包容量且总价值最大？输出最大价值。

## 思路分析

拿到一个物品存在两种选择：

1. 放入背包
   * 物品总个数-1
   * 背包的当前容量-vi
2. 不放入背包
   * 物品总个数不变
   * 背包的当前容量不变

因此我们要关注两个变量（物品个数和背包容量）

考虑一个二维数组 `dp[i][j]`，数组的值表示当前背包中物品的价值，i表示第几个物品，j表示当前背包容量

拿到一个物品，那么当前的总价值可以表示为：

1. 放入背包
   * `dp[i-1][j-vi]+wi`
2. 不放入背包
   * `dp[i-1][j]`

那么最终想要让物品的总价值最高，就在两个选择中选取总价值最高的方案记录进数组，有方程

`dp[i][j] = Max(dp[i-1][j] , dp[i-1][j-vi]+wi)`

## 代码实现

```java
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
```
