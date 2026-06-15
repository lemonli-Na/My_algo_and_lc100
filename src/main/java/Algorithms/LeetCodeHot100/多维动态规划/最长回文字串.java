package Algorithms.LeetCodeHot100.多维动态规划;

//这题没用动态规划
public class 最长回文字串 {
  public String longestPalindrome(String s) {
    int left = 0; int right = 0;
    //考虑两种情况：
    // 1、回文串的长度是奇数
    // 2、回文串的长度是偶数
    for (int i = 0; i < s.length(); i++){
      //回文串是奇数
      int lenOdd = lengthOfSubstr(s,i,i);
      //回文串是偶数
      int lenEven = lengthOfSubstr(s, i, i + 1);
      int lenMax = Math.max(lenOdd, lenEven);
      if (lenMax > right - left) {
        left = i - (lenMax - 1) / 2;
        right = i + lenMax / 2;
      }
    }
    //java中substring的规则是“左闭右开”
    return s.substring(left,right + 1);
  }

  public int lengthOfSubstr(String s,int left,int right){
    while(left >= 0 && right <= s.length() - 1 && s.charAt(left) == s.charAt(right)){
      left--;
      right++;
    }
    return right - left - 1;
  }

  public static void main(String[] args){
    最长回文字串 test = new 最长回文字串();
    String s = "babad";
    String res = test.longestPalindrome(s);
    System.out.println(res);
  }
}
