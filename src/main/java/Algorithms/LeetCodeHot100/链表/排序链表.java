package Algorithms.LeetCodeHot100.链表;

public class 排序链表 {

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


    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;

        // 1. 先计算链表长度
        int length = 0;
        ListNode node = head;
        while (node != null) {
            length++;
            node = node.next;
        }

        // 2. 哑节点，方便操作
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 3. 自底向上迭代，每轮处理小段长度
        // 1-2-4-16通过合并得来，看看归并排序算法示例
        for (int subLength = 1; subLength < length; subLength *= 2) {
            //写在循环内部就是说每次遍历都要重新赋值pre和cur
            ListNode prev = dummy; // 已排序部分尾部
            ListNode curr = dummy.next; // 下一段起点

            while (curr != null) {
                // 3.1 切出第一段 head1
                ListNode head1 = curr;
                //这里移动cur是移动到head1所对应链表的尾部索引，为了切分head2做准备
                //curr.next这个条件是为了切分最后一部分的时候禁止越界用的
                for (int i = 1; i < subLength && curr.next != null; i++) {
                    curr = curr.next;
                }

                // 3.2 切出第二段 head2
                ListNode head2 = curr.next;
                curr.next = null; // 断开 head1
                curr = head2;
                for (int i = 1; i < subLength && curr != null && curr.next != null; i++) {
                    curr = curr.next;
                }

                // 3.3 记录下一段的起点
                ListNode next = null;
                if (curr != null) {
                    next = curr.next;
                    curr.next = null; // 断开 head2
                }

                // 3.4 合并 head1 和 head2
                ListNode merged = mergeTwoLists(head1, head2);

                // 3.5 接回 prev
                prev.next = merged;
                while (prev.next != null) prev = prev.next;

                // 3.6 移动 curr 到下一段
                curr = next;
            }
        }
        return dummy.next;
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
