package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.List;

public class 分割回文串 {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<List<String>>();
        List<String> path = new ArrayList<String>();
        backTrack(result,path,0,s);
        return result;
    }
    public void backTrack(List<List<String>> result, List<String> path, int position, String s){
        //递归结束条件
        if(position == s.length()){
            result.add(new ArrayList<String>(path));
            return;
        }
        //遍历所有的切分位置
        for(int i = position; i < s.length(); i++){
            if(isPalindrome(s.substring(position,i+1))){
                path.add(s.substring(position,i+1));
                backTrack(result,path,i + 1,s);
                path.remove(path.size() - 1);
            }   
        }
    }
    public Boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
