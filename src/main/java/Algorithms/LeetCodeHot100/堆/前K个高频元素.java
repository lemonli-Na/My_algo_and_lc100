package Algorithms.LeetCodeHot100.堆;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class 前K个高频元素 {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            if (minHeap.size() < k) {   // 堆的大小就是nums中所有不相同的数字，k表示频率第几高，因此k的取值范围在1~size之间
                minHeap.offer(new int[]{num, freq});
            }else if (freq > minHeap.peek()[1]){    // 如果当前数字的频率比堆顶的数字的频率高，则将堆顶的数字弹出，将当前数字加入堆中
                minHeap.poll();
                minHeap.offer(new int[]{num, freq});
            }
        }
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = minHeap.poll()[0];
        }
        return res;
    }
}
