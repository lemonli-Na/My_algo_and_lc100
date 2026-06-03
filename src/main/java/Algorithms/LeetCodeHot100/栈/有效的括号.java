package Algorithms.LeetCodeHot100.栈;

import java.util.Stack;

public class 有效的括号 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // 遇到左括号，将对应的右括号压入栈中
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            }
            // 遇到右括号，检查栈顶元素是否匹配
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty() || c != stack.peek()) {
                    return false; // 栈为空或不匹配，返回false
                }
                stack.pop(); // 匹配成功，弹出栈顶元素
            } else {
                // 如果字符串包含非法字符，返回false
                return false;
            }
        }
        // 最后判断栈是否为空，确保所有括号都匹配
        return stack.isEmpty();
    }


}
