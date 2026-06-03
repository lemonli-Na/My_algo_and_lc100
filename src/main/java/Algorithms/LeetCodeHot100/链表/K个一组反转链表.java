package Algorithms.LeetCodeHot100.链表;

public class K个一组反转链表 {


    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }


    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummyHead = new ListNode(-1);
        dummyHead.next = head;
        ListNode pre = dummyHead;
        ListNode cur = dummyHead;
        while (true) {
            for (int i = 0; i < k; i++) {
                cur = cur.next;
                if (cur == null) {break;}
            }
            if (cur == null) {break;}
            //记录下一组的链表的头结点
            ListNode next = cur.next;
            //先要让cur的后继结点置空
            cur.next = null;
            //反转链表
            ListNode newTail = pre.next;
            //连接头节点
            pre.next = reverseList(pre.next);
            //连接尾结点
            newTail.next = next;
            //重置cur和pre
            pre = newTail;
            cur = newTail;
        }
        return dummyHead.next;
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
