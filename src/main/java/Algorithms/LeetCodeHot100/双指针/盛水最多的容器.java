package Algorithms.LeetCodeHot100.双指针;

public class 盛水最多的容器 {
    public int maxArea(int[] height) {

        //只动小的，大的别动
        int max = 0;
        int result = 0;
        int head = 0;
        int tail = height.length - 1;
        while (head < tail) {
            if (height[head] < height[tail]) {
                result = height[head] * (tail - head);
            } else {
                result = height[tail] * (tail - head);
            }
            max = Math.max(result, max);
            if (height[head] < height[tail]) {
                head++;
            } else {
                tail--;
            }
        }
        return max;
    }
}
