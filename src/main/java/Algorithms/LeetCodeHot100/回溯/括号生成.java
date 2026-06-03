package Algorithms.LeetCodeHot100.回溯;

import java.util.ArrayList;
import java.util.List;

public class 括号生成 {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        backTrack(res, sb, 0, n, 0, 0);
        return res;
    }

    public void backTrack(List<String> res, StringBuilder sb, int index, int n, int left, int right) {
        //递归退出条件
        if (index == 2*n){
            res.add(sb.toString());
            return;
        }
        // 优先遍历左括号
        if (left < n){
            sb.append('(');
            backTrack(res, sb, index + 1, n, left + 1, right);
            //撤销最后添加的左括号
            sb.deleteCharAt(sb.length() - 1);
        }
        if (right < left){
            sb.append(')');
            backTrack(res, sb, index + 1, n, left, right + 1);
            //撤销最后添加的右括号
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        括号生成 test = new 括号生成();
        System.out.println(test.generateParenthesis(3).toString());
    }
}
