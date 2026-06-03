package Algorithms.LeetCodeHot100.链表;

public class 删除链表的倒数第N个结点 {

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

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummyHead = new ListNode(-1);
        dummyHead.next = head;
        ListNode fast = dummyHead;
        ListNode slow = dummyHead;
        //这里让快指针先走N步
        for(int i = 0; i<n; i++){
            if(fast == null){
                break;
            }
            fast = fast.next;
        }
        //快指针慢指针同步快慢
        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }
        //遍历完成后slow总是指向待删除结点的先前结点
        if(slow.next.next != null){
            slow.next = slow.next.next;
        }else{
            slow.next = null;
        }
        return dummyHead.next;
    }

}
