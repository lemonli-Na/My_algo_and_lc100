package Algorithms.LeetCodeHot100.栈;

import java.util.Stack;

public class MinStack {
    Stack<Integer> min;
    Stack<Integer> stk;

    public MinStack() {
        min = new Stack<>();
        stk = new Stack<>();
        min.push(Integer.MAX_VALUE);
    }

    public void push(int val) {
        stk.push(val);
        if (!min.isEmpty()&&min.peek()>val){
            min.push(val);
        }else{
            min.push(min.peek());
        }
    }

    public void pop() {
        stk.pop();
        min.pop();
    }

    public int top() {
        return stk.peek();
    }

    public int getMin() {
        return min.peek();
    }
}
