package Algorithms.LeetCodeHot100.链表;

public class 环形链表2 {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        boolean isCycle = false;
        while (fast != null && fast.next != null) {
            if (!isCycle) {
                slow = slow.next;
                fast = fast.next.next;
                if (fast == slow) {isCycle = true;}
            }else{
                //能进入这个判断的，说明链表必定有环！
                //记录相遇位置
                ListNode meetPos = slow;
                //重置慢指针
                slow = head;
                while (true) {
                    //调整快指针
                    fast = fast.next;
                    //再次相遇
                    if (fast == slow) {
                        return slow;
                    } else if (fast == meetPos) {
                        slow = slow.next;
                    }
                }
            }
        }
        return null;
    }
}
