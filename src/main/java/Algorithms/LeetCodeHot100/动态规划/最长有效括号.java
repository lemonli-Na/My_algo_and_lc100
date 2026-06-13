package Algorithms.LeetCodeHot100.动态规划;

import java.util.Stack;

public class 最长有效括号 {
  public int longestValidParentheses(String s) {
    int curMax = 0;
    Stack<Integer> stk = new Stack<>();
    stk.push(-1);
    for (int i = 0; i < s.length(); i++){
      if (s.charAt(i) == '(') {
        stk.push(i);
      }else{
        stk.pop();
        if (stk.isEmpty()) {
          stk.push(i);
        }else{
          curMax = Math.max(curMax, i - stk.peek());
        }
      }
    }
    return curMax;
  }
}
