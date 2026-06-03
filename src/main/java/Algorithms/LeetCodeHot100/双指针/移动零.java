package Algorithms.LeetCodeHot100.双指针;

public class 移动零 {
    public void moveZeroes(int[] nums) {
        //遍历不为0的元素,将所有不为0的元素依次放在数组前面
        int head = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[head] = nums[i];
                head++;
            }
        }
        //根据数组长度和非零元素个数，补零
        for (int j = nums.length - 1; j > head - 1; j--) {
            nums[j] = 0;
        }
    }

}
