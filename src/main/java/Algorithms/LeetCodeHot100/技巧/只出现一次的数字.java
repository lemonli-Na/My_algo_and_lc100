package Algorithms.LeetCodeHot100.技巧;

/*
  妙啊
 */

//本题使用异或(^)运算符
//^:相同为0，不同为1,例如4^1=5
//异或运算具有交换律结合率，因此我们不断去异或数组中的每一个元素，可以让相同的元素互相抵消，只有一个的元素留下来
public class 只出现一次的数字 {
    public int singleNumber(int[] nums) {
        int single = 0;
        for (int num : nums) {
            single ^= num;
        }
        return single;
    }
}
