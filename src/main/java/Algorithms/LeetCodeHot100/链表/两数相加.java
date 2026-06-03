package Algorithms.LeetCodeHot100.链表;

public class 两数相加 {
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

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        //LinkedList<Integer> list = new LinkedList<>();
        ListNode dummyHead = new ListNode(0);
        ListNode cur = dummyHead;
        //记录进位
        boolean isCarry = false;
        //先进行相加
        while(l1 != null && l2 != null){
            int sum = l1.val + l2.val;
            if(isCarry == true){
                cur.next = new ListNode((sum + 1)%10);
                //list.add(sum%10 + 1);
                sum = sum + 1;
            }else{
                cur.next = new ListNode(sum%10);
                //list.add(sum%10);
            }
            if(sum >= 10){
                isCarry = true;
            }else{
                isCarry = false;
            }
            l1 = l1.next;
            l2 = l2.next;
            cur = cur.next;
        }
        while(l1 == null && l2 != null){
            if (isCarry == true){
                if (l2.val + 1 < 10){
                    cur.next = new ListNode(l2.val + 1);
                    isCarry = false;
                }else{
                    cur.next = new ListNode(0);
                    isCarry = true;
                }
            }else{
                cur.next = new ListNode(l2.val);
            }
            cur = cur.next;
            l2 = l2.next;
        }
        while(l2 == null && l1 != null){
            if (isCarry == true){
                if (l1.val + 1 < 10){
                    cur.next = new ListNode(l1.val + 1);
                    isCarry = false;
                }else{
                    cur.next = new ListNode(0);
                    isCarry = true;
                }
            }else{
                cur.next = new ListNode(l1.val);
            }
            cur = cur.next;
            l1 = l1.next;
        }
        if(isCarry == true){
            cur.next =  new ListNode(1);
            //list.add(1);
        }
        return dummyHead.next;
    }
}
