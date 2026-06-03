package Algorithms.LeetCodeHot100.图论;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class 课程表 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> graph = new ArrayList<>();
        //构建初始的图
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        // 1. 构建图并统计入度
        // cp[0] 是 cp[1] 的先修课程
        // 利用inDegree数组统计每个课程的先修课程数量，其索引表示课程编号
        // graph存储每个课程的先修课程列表，其索引表示课程编号
        for (int[] cp : prerequisites) {
            inDegree[cp[0]]++;
            graph.get(cp[1]).add(cp[0]);
        }

        // 2. 将所有入度为 0 的课程入队
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        // 3. 开始“修课”并消除依赖
        int count = 0;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            count++; // 每修完一门，计数加 1

            //遍历修读完curr后可以修读哪些课程
            //这个graph.get(curr)表示curr的后续课程列表,是一个list
            for (int neighbor : graph.get(curr)) {
                inDegree[neighbor]--; // 后续课程的依赖减 1
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor); // 依赖清零，可以修了
                }
            }
        }

        // 4. 如果修完的课等于总课数，说明无环
        return count == numCourses;
    }
}
