package Algorithms.LeetCodeHot100.栈;


import java.util.Stack;

public class 柱状图中最大的矩形 {
    public int largestRectangleArea(int[] heights) {
        int area = 0;
        Stack<Integer> indexStk = new Stack<>();
        indexStk.push(0);
        for (int i = 1; i< heights.length; i++){
            // 即将入栈的柱子高于栈顶的柱子，直接入栈
            if (heights[i] > heights[indexStk.peek()]){
                indexStk.push(i);
            }
            // 即将入栈的柱子低于栈顶的柱子
            if (heights[i] < heights[indexStk.peek()]){
                // 对栈中的柱子进行结算
                // 获取高度
                int height = heights[indexStk.pop()];
                // 获取宽度
                int width = i - indexStk.peek() - 1;
                // 计算面积
                int temp = Math.max(heights[i], width * height);
                area = Math.max(area, temp);
            }
        }
        return 0;
    }
}
