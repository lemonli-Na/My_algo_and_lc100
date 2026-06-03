package Algorithms.LeetCodeHot100.链表;

public class 合并两个有序链表 {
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

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode curIndex1 = list1, curIndex2 = list2;
        ListNode dummyHead = new ListNode(-1);
        dummyHead.next = list1;
        ListNode preIndex1 = dummyHead;
        while(curIndex1 != null && curIndex2 != null){
            if (curIndex1.val < curIndex2.val){
                preIndex1 = preIndex1.next;
                curIndex1 = curIndex1.next;
            }else{
                //首先记录待插入节点的下一个节点
                ListNode temp = curIndex2.next;
                //让待插入结点指向插入结点
                curIndex2.next = curIndex1;
                //原先前结点指向新结点
                preIndex1.next = curIndex2;
                //待插入结点更新
                curIndex2 = temp;
                //因为你插入了一个结点，先前结点已经被改变了，因此要移动先前结点
                preIndex1 = preIndex1.next;
            }
        }
        if (curIndex2 != null) {
            preIndex1.next = curIndex2;
        }
        return dummyHead.next;
    }
}
