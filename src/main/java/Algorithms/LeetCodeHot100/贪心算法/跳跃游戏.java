package Algorithms.LeetCodeHot100.贪心算法;

public class 跳跃游戏 {
  public boolean canJump(int[] nums) {
    //存储最后一个元素的下标
    int lastPos = nums.length - 1;
    for(int i = nums.length - 2; i >= 0; i--){
      if (nums[i] + i >= lastPos){
        lastPos = i;
      }else{
        continue;
      }
    }
    return lastPos == 0;
  }
}
