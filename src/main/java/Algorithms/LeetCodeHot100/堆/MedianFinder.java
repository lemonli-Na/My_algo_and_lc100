package Algorithms.LeetCodeHot100.堆;
import java.util.PriorityQueue;
public class MedianFinder {
    // 使用两个优先队列来存储数据流中小于等于中位数和大于中位数的元素
    private PriorityQueue<Integer> maxHalf;
    private PriorityQueue<Integer> minHalf;
    // 对优先队列进行初始化
    public MedianFinder() {
        maxHalf = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        minHalf = new PriorityQueue<>((a, b) -> Integer.compare(a, b));
    }

    public void addNum(int num) {
        // 采用先添加再调整的策略
        if(maxHalf.isEmpty() || num <= maxHalf.peek()) {
            maxHalf.offer(num);
        } else {
            minHalf.offer(num);
        }
        // 调整两个优先队列的大小，使得它们的大小差不超过1
        if (maxHalf.size() > minHalf.size() + 1) {
            minHalf.offer(maxHalf.poll());
        } else if (minHalf.size() > maxHalf.size()) {
            maxHalf.offer(minHalf.poll());
        }
    }

    public double findMedian() {
        if (maxHalf.size() == minHalf.size()) {
            return (maxHalf.peek() + minHalf.peek()) / 2.0;
        } else {
            return minHalf.peek();
        }
    }
}
