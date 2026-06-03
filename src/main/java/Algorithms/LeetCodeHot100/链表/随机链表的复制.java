package Algorithms.LeetCodeHot100.链表;

public class 随机链表的复制 {

    public static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }


    public Node copyRandomList(Node head) {
        Node cur = head;
        //首先复制每个结点
        //复制next指针
        while (cur != null) {
            Node newNode = new Node(cur.val);
            Node next = cur.next;
            cur.next = newNode;
            newNode.next = next;
            cur = next;
        }
        //复制random指针
        cur = head;
        while(cur != null) {
            cur.next.random = cur.random.next;
            cur = cur.next.next;
        }
        //拆分链表
        cur = head;
        Node newNode = head.next;
        Node newHead = newNode;
        while (cur != null) {
            cur.next = cur.next.next;               // 恢复旧链表
            if (newNode != null && newNode.next != null) {
                newNode.next = newNode.next.next;         // 连接新链表
            }
            cur = cur.next;
            if (newNode != null) {
                newNode = newNode.next;
            }
        }
        return newHead;
    }
}
