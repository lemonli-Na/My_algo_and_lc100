package Algorithms.LeetCodeHot100.栈;

import java.util.ArrayDeque;
import java.util.Deque;
// 单调栈是最优解，这个不是
public class 每日温度 {
    public int[] dailyTemperatures(int[] temperatures) {
        // 创建一个结果数组并且维护一个单调队列
        int[] res = new int[temperatures.length];
        Deque<Integer> indexDeq = new ArrayDeque<>();
        // 初始化
        indexDeq.offerLast(0);
        int curIndex = 1;
        while(!indexDeq.isEmpty() && curIndex < temperatures.length) {
            // 即将入队的元素比最大值大，那么元素逐个出队
            if (temperatures[curIndex] > temperatures[indexDeq.peekLast()]) {
                while (!indexDeq.isEmpty()){
                    int tempIndex = indexDeq.pollLast();
                    res[tempIndex] = curIndex -  tempIndex;
                }
                indexDeq.offerLast(curIndex);
                // 即将入队的元素小于队列中的最小值
            } else if (temperatures[curIndex] < temperatures[indexDeq.peekFirst()]) {
                indexDeq.offerFirst(curIndex);
                // 即将入队的元素介于最大值与最小值之间
            } else {
                //依次的从头部（最小值端）比对每一个元素直到遇到比当前索引大的值
                while (!indexDeq.isEmpty() && temperatures[curIndex] > temperatures[indexDeq.peekFirst()]) {
                    int tempIndex = indexDeq.pollFirst();
                    res[tempIndex] = curIndex - tempIndex;
                }
                indexDeq.offerFirst(curIndex);
            }
            curIndex++;
        }
        while (!indexDeq.isEmpty()) {
            res[indexDeq.pollLast()] = 0;
        }
        return res;
    }


    public static void main(String[] args) {
        int[] temperatures = new int[]{73,74,75,71,69,72,76,73};
        每日温度 test = new 每日温度();
        int[] res = test.dailyTemperatures(temperatures);
        for (int re : res) {
            System.out.print(re + " ");
        }
    }
}
