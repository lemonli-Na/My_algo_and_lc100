package Algorithms.LeetCodeHot100.动态规划;

public class 打家劫舍 {
  public int rob(int[] nums) {
    // 假设我使用dp[i]来表示我抢了第i间房间后，金额的加总
    // 如果我选择抢第i间房间，那么金额就必须在抢完第i间房子后达到最大值
    // 如果我不选择抢第i间房，那么金额就必须在抢完第i-1间房子后达到最大值
    // 因此状态方程 dp[i] = max{dp[i-1],dp[i]}
    // 我们改变一下上面的等式 我们需要考虑dp[i]之前的金额总数
    // 因此状态方程 dp[i] = max{dp[i-1],dp[i-2]+nums[i]}

    // 定义数组
    int[] dp = new int[nums.length];
    if (nums.length == 1) {
      return nums[0];
    }
    if (nums == null) {
      return 0;
    }
    // 初始化
    dp[0] = nums[0];
    dp[1] = Math.max(nums[1], nums[0]);
    // 索引从2号开始，每一步都求最优解
    for (int i = 2; i < nums.length; i++) {
      dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
    }
    return dp[nums.length - 1];
  }
}
