package Algorithms.LeetCodeHot100.贪心算法;

public class 跳跃游戏2 {
  public int jump(int[] nums) {
    int lastPos = nums.length - 1;
    int jumpPos = lastPos;
    int step = 0;
    while (lastPos > 0) {
      for (int i = lastPos - 1; i >= 0; i--) {
        if (nums[i] + i >= lastPos) {
          jumpPos = i;
        } else {
          continue;
        }
      }
      lastPos = jumpPos;
      step++;
    }
    return step;
  }
}
