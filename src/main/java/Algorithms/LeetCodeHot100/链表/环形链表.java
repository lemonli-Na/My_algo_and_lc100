package Algorithms.LeetCodeHot100.链表;

public class 环形链表 {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    //快慢指针判断链表环
    //本质的原理在于一个跑的快的人在一个圈内一定可以追上跑得慢的人，只要圈数足够多
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while(fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                return true;
            }
        }
        return false;
    }

}
