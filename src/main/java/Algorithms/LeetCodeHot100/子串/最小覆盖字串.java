package Algorithms.LeetCodeHot100.子串;

import java.util.HashMap;

/**
 * 给你一个字符串 s 、一个字符串 t 。返回 s 中涵盖 t 所有字符的最小子串。如果 s 中不存在涵盖 t 所有字符的子串，则返回空字符串 "" 。
 * 注意：
 * 对于 t 中重复字符，我们寻找的子字符串中该字符数量必须不少于 t 中该字符数量。
 * 如果 s 中存在这样的子串，我们保证它是唯一的答案。
 * <p>
 * 示例 1：
 * 输入：s = "ADOBECODEBANC", t = "ABC"
 * 输出："BANC"
 * 解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
 * <p>
 * 示例 2：
 * 输入：s = "a", t = "a"
 * 输出："a"
 * 解释：整个字符串 s 是最小覆盖子串。
 * <p>
 * 示例 3:
 * 输入: s = "a", t = "aa"
 * 输出: ""
 * 解释: t 中两个字符 'a' 均应包含在 s 的子串中，
 * 因此没有符合条件的子字符串，返回空字符串。
 */
public class 最小覆盖字串 {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        // 记录需要的字符
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // 原始字符数组
        char[] chars = s.toCharArray();
        // 滑动窗口
        int left = 0, right = 0;
        // 计数器
        int count = t.length();
        // 记录长度
        int resultLength = Integer.MAX_VALUE;
        // 记录字串的起始位置
        int resultStart = 0;

        // 合法性判断
        if (s.isEmpty() || t.isEmpty() || s.length() < t.length()) {
            return "";
        }

        while (right < chars.length) {
            if (map.containsKey(chars[right])) {
                map.put(chars[right], map.get(chars[right]) - 1);
                if (map.get(chars[right]) >= 0) {
                    // 成功匹配一个字符
                    count--;
                }
            }
            // 完全匹配

            // 窗口右移
            while (count == 0) {
                // 判断是否是最小子串
                if (resultLength > right - left + 1) {
                    resultLength = right - left + 1;
                    resultStart = left;
                }
                if (map.containsKey(chars[left])) {
                    map.put(chars[left], map.get(chars[left]) + 1);
                    if (map.get(chars[left]) > 0) {
                        count++; // 从0增至1时，说明窗口已不满足条件
                    }
                }
                left++;
            }
            right++;
        }
        return resultLength == Integer.MAX_VALUE ?
                "" : s.substring(resultStart, resultStart + resultLength);
    }

    public static void main(String[] args) {
        最小覆盖字串 test = new 最小覆盖字串();
        System.out.println(test.minWindow("ADOBECODEBANC", "ABC"));
    }
}
