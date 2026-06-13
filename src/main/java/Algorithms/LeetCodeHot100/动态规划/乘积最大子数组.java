package Algorithms.LeetCodeHot100.动态规划;

public class 乘积最大子数组 {
  public int maxProduct(int[] nums) {
    int n = nums.length;
    int[] max_dp = new int[n];
    int[] min_dp = new int[n];
    max_dp[0] = nums[0];
    min_dp[0] = nums[0];
    for (int i = 1; i < nums.length; i++) {
      max_dp[i] = Math.max(max_dp[i - 1] * nums[i], Math.max(min_dp[i - 1] * nums[i], nums[i]));
      min_dp[i] = Math.min(max_dp[i - 1] * nums[i], Math.min(min_dp[i - 1] * nums[i], nums[i]));
    }
    // 此时max和min记录了所有位置的最大和最小值
    int max = max_dp[0];
    for (int i = 0; i < max_dp.length; i++) {
      max = Math.max(max, max_dp[i]);
    }
    return max;
  }
}
