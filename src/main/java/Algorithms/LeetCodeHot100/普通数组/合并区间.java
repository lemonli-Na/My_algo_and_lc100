package Algorithms.LeetCodeHot100.普通数组;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class 合并区间 {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 1){
            return intervals;
        }
        List<int[]> result = new ArrayList<>();
        //先对区间进行排序，区间左侧必须是递增的就好了
        for (int i = 0; i < intervals.length; i++) {
            for (int j = i + 1; j < intervals.length; j++) {
                //对区间的右边界进行升序排序
                if (intervals[i][1] > intervals[j][1]) {
                    int temp1, temp2;
                    temp1 = intervals[i][0];
                    temp2 = intervals[i][1];
                    intervals[i][0] = intervals[j][0];
                    intervals[i][1] = intervals[j][1];
                    intervals[j][0] = temp1;
                    intervals[j][1] = temp2;
                }
            }
        }
        int left = 0, right = 1;
        while (right < intervals.length) {
            //判断两个区间是否有重叠部分
            if (intervals[left][1] >= intervals[right][0]) {
                // 如果重叠，比较左边界
                // 如果一个区间被完全被包含在另一个区间中，那么我们可以直接将大区间加入结果中
                if (intervals[left][0] >= intervals[right][0]){
                    result.add(intervals[right]);
                    right++;
                    left = right - 1;
                } else {
                    //如果两个区间并没有包含关系，只是重叠一部分,那么将这两个区间合并
                    //左边界取较小的值，右边界取较大的值
                    intervals[right][0] = intervals[left][0];
                    //合并后将区间加入结果
                    result.add(intervals[right]);
                    right++;
                    left = right - 1;
                }
            } else {
                //如果两个边界没有重叠，那么
                result.add(intervals[right]);
                right++;
                left = right - 1;
            }
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        合并区间 test = new 合并区间();
        System.out.println(Arrays.deepToString(test.merge(new int[][]{{5, 6}, {1, 4}})));
    }
}
