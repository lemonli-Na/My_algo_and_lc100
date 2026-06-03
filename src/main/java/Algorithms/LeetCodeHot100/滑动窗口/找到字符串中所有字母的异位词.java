package Algorithms.LeetCodeHot100.滑动窗口;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
 * <p>
 * 示例 1:
 * 输入: s = "cbaebabacd", p = "abc"
 * 输出: [0,6]
 * 解释:
 * 起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
 * 起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
 * <p>
 * 示例 2:f
 * 输入: s = "abab", p = "ab"
 * 输出: [0,1,2]
 * 解释:
 * 起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
 * 起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
 * 起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。
 */
public class 找到字符串中所有字母的异位词 {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character, Integer> Map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        //先将p中的字符加入map中
        for (char c : p.toCharArray()) {
            Map.put(c, Map.getOrDefault(c, 0) + 1);
        }
        //创建滑动窗口
        int left = 0, right = 0;
        //定义计数器，注意这个计数器是用来判断，成功的匹配了多少字符，而不是匹配了几种字符！！！
        int count = 0;
        char[] chars = s.toCharArray();
        while (right < chars.length) {
            // 先判断当前字符是否在map中
            if (Map.containsKey(chars[right])) {
                //匹配到一个字符，表中待匹配字符的数量要减一
                Map.put(chars[right], Map.get(chars[right]) - 1);
                if (Map.get(chars[right]) >= 0) {
                    // 说明这是一个“有用的字符”，匹配到一个
                    //为什么要有这个判断呢？假设给定的s = "bab" p = "abc",s中的所有字符都可以在哈希表内匹配到，但是
                    //字母b的计数是-1因为多匹配了一个，为了排除这种情况，必须要在所有字母的计数都大于等于0的时候匹配成功
                    count++;
                }
                //匹配成功的逻辑
                //1，窗口长度等于匹配字符串长度，2，计数器等于匹配字符串长度
                if (right - left + 1 == p.length()) {
                    if (count == p.length()) {
                        list.add(left);
                    }
                    // 收缩左边界
                    //这是一个逐步初始化的过程，与右边界移动逻辑相反
                    if (Map.containsKey(chars[left])) {
                        if (Map.get(chars[left]) >= 0) {
                            count--;
                        }
                        Map.put(chars[left], Map.get(chars[left]) + 1);
                    }
                    left++;
                }
                right++;
            } else {
                // 重置窗口
                while (left < right) {
                    //先恢复Map中的值
                    if (Map.containsKey(chars[left])) {
                        if (Map.get(chars[left]) >= 0) {
                            count--;
                        }
                        Map.put(chars[left], Map.get(chars[left]) + 1);
                    }
                    left++;
                }
                // 跳过当前这个无效字符
                right++;
                left = right;
            }
        }
        return list;
    }
}
