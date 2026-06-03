package Algorithms.LeetCodeHot100.哈希;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class 字母异位词分组 {
    public List<List<String>> groupAnagrams(String[] strs) {
        int classification = 0;
        HashMap<String,Integer> HashTable = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for (String str : strs) {
            //每当我们拿到一个字符串，先将这个字符串转换为字符数组
            char[] arr = str.toCharArray();
            //对该字符数据进行排序(没想到吧，字符也可以被排序)
            Arrays.sort(arr);
            //将排序后的字符数组拼接为字符串
            String SortedString = new String(arr);
            //将这个字符串与哈希表内的字符串进行比对
            if (HashTable.containsKey(SortedString)) {
                //如果这个排序后的字符串可以在哈希表内找到，那么将原字符串添加到对应的集合
                int index =  HashTable.get(SortedString);
                result.get(index).add(str);
            } else {
                //创建新列表
                List<String> list = new ArrayList<>();
                //将原字符串加入这个列表
                list.add(str);
                //将这个列表加入结果列表
                result.add(list);
                //将排序字符串加入哈希表
                HashTable.put(SortedString,classification);
                classification++;
            }
        }
        return result;
    }
}
