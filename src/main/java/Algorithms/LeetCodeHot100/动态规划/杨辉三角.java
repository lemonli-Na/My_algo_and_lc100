package Algorithms.LeetCodeHot100.动态规划;

import java.util.ArrayList;
import java.util.List;

public class 杨辉三角 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        if (numRows < 1) {
            return res;
        }
        for (int i = 0; i<numRows; i++){
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j<=i; j++){
                //将第一个和最后一个元素填1
                if (j == 0 || j == i){
                    row.add(1);
                }else{
                    //其他元素就是上一行的两个元素之和
                    row.add(res.get(i-1).get(j-1) + res.get(i-1).get(j));
                }
            }
            res.add(row);
        }
        return res;
    }
}
