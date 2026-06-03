package Algorithms.LeetCodeHot100.技巧;

import java.util.Arrays;

public class 颜色分类 {
    public void sortColors(int[] nums) {
        int[] colorDict = new int[3];
        for (int num : nums) {
            colorDict[num]++;
        }
        int index = 0;
        for (int i = 0; i < colorDict.length; i++){
            for (int j = 0; j < colorDict[i]; j++){
                nums[j + index] = i;
            }
            index = colorDict[i] + index;
        }
    }

    public static void main(String[] args){
        int[] nums = {2,0,2,1,1,0};
        颜色分类 s = new 颜色分类();
        s.sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }
}
