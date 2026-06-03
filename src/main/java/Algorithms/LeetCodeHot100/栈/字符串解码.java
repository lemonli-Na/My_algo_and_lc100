package Algorithms.LeetCodeHot100.栈;

import java.util.Stack;

public class 字符串解码 {
    public String decodeString(String s) {
        Stack<Integer> numStk = new Stack<>();
        Stack<StringBuilder> strStk = new Stack<>();
        StringBuilder cur = new StringBuilder();
        int num = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                // 处理数字, 注意可能是多位数字，需要累加
                // c - '0' 只能将0-9的字符转换为对应的整数
                // 其他字符的ASCII码值都大于'9'的ASCII码值，所以不会被错误地转换
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                numStk.push(num);
                strStk.push(cur);
                // 每次遇到'['就意味着我们要开启一个字符处理流程
                // 初始化num和cur
                num = 0;
                cur = new StringBuilder();
            } else if (c == ']') {
                // 这里出栈的是一个完整的字符串
                StringBuilder tmp = strStk.pop();
                // 复制n次
                tmp.append(cur.toString().repeat(numStk.pop()));
                cur = tmp;
            } else {
                // 这里直接对字符进行追加，避免了栈中字符出栈造成逆序
                cur.append(c);
            }
        }
        return cur.toString();
    }

}
