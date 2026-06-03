package Algorithms.LeetCodeHot100.滑动窗口;

import java.util.HashMap;

public class 无重复字符的最长字串 {

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        char[] chars = s.toCharArray();
        int pre = 0;
        int end = 0;
        int result = 0;

        while (pre < chars.length && end < chars.length) {
            if (!map.containsKey(chars[end]) || map.get(chars[end]) < pre) {
                // 字符不存在或在当前窗口之外，更新位置
                map.put(chars[end], end);
                end++;
                // 每次移动后都计算当前窗口长度
                result = Math.max(result, end - pre);
            } else {
                // 遇到重复字符，移动pre到重复位置的下一位
                pre = map.get(chars[end]) + 1;
            }
        }
        // 最后再确认一次最大值
        result = Math.max(result, end - pre);
        return result;
    }
}
