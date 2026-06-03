package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class 电话号码的字母组合 {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        HashMap<Character,String> phoneMap = new HashMap<>();
        phoneMap.put('2',"abc");
        phoneMap.put('3',"def");
        phoneMap.put('4',"ghi");
        phoneMap.put('5',"jkl");
        phoneMap.put('6',"mno");
        phoneMap.put('7',"pqrs");
        phoneMap.put('8',"tuv");
        phoneMap.put('9',"wxyz");
        backTrack(digits,0,res,sb,phoneMap);
        return res;
    }

    public void backTrack(String digits,
                          int index,
                          List<String> res,
                          StringBuilder sb,
                          HashMap<Character,String> phoneMap){
        //递归退出条件
        if (index == digits.length()){
            res.add(sb.toString());
        }else{
            //获取数字
            char digit = digits.charAt(index);
            //获取数字对应的字母
            String letter = phoneMap.get(digit);
            //遍历字母
            for (int i = 0; i < letter.length(); i++) {
                char c = letter.charAt(i);
                sb.append(c);
                //回溯
                backTrack(digits,index+1,res,sb,phoneMap);
                //撤销
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }

    public static void main(String[] args) {
        电话号码的字母组合 a = new 电话号码的字母组合();
        System.out.println(a.letterCombinations("23").toString());
    }
}
