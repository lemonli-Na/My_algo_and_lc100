package Algorithms.LeetCodeHot100.动态规划;

public class 分割等和子集 {
  public boolean canPartition(int[] nums) {
    int n = nums.length;
    int sum = 0;
    for (int num : nums) {
      sum += num;
    }
    if (sum % 2 != 0) {
      return false;
    }
    boolean dp[][] = new boolean[n][sum / 2 + 1];
    for (int i = 0; i < n; i++) {
      dp[i][0] = true;
    }
    if (nums[0] <= sum / 2) {
      dp[0][nums[0]] = true;
    }
    for (int i = 1; i < n; i++) {
      for (int j = 1; j <= sum / 2; j++) {
        if (j < nums[i]) {
          dp[i][j] = dp[i - 1][j];
        } else {
          dp[i][j] = dp[i - 1][j] || dp[i - 1][j - nums[i]];
        }
      }
    }
    return dp[n - 1][sum / 2];
  }
}
