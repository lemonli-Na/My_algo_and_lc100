package Algorithms.LeetCodeHot100.链表;
import java.util.HashMap;
public class LRUCache {
    //定义双向链表节点
    public static class DoubleLinkedNode {
        int key;
        int val;
        DoubleLinkedNode prev;
        DoubleLinkedNode next;

        public DoubleLinkedNode() {
        }

        public DoubleLinkedNode(int key, int val) {
            this.key = key;
            this.val = val;
        }

        public DoubleLinkedNode(int key, int val, DoubleLinkedNode prev, DoubleLinkedNode next) {
            this.key = key;
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }

    //按照读取顺序删除结点
    public void removeByRead() {
        map.remove(head.next.key);
        head.next = head.next.next;
        head.next.prev = head;
        size--;
    }

    //添加结点
    //新添加的结点在tail端
    public void addByRead(DoubleLinkedNode node) {
        node.prev = tail.prev;
        node.prev.next = node;
        tail.prev = node;
        node.next = tail;
        map.put(node.key, node);
        size++;
    }

    //移动结点：保证在双向链表中，tail端是最新的，head端是最旧的
    //方法传递一个被查询的结点
    public void moveByRead(DoubleLinkedNode node) {
        //先将这个结点删除
        node.prev.next = node.next;
        node.next.prev = node.prev;
        //再将这个结点尾插
        node.prev = tail.prev;
        node.prev.next = node;
        tail.prev = node;
        node.next = tail;
    }

    private int size = 0;
    private int capacity;
    private HashMap<Integer, DoubleLinkedNode> map = new HashMap<>();
    //为什么要在外面定义？
    //你会发现你不在外面定义，你put的时候连接结点没有结点可以用
    DoubleLinkedNode head;
    DoubleLinkedNode tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        //对head和tail进行始始化
        head = new DoubleLinkedNode();
        tail = new DoubleLinkedNode();
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        //如果不包含key就返回-1，如果包含就返回值
        if (!map.containsKey(key)) {
            return -1;
        } else {
            //如果这个结点被查询就相当于被用了一次，必须要移动这个结点
            moveByRead(map.get(key));
            return map.get(key).val;
        }
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            //获取
            DoubleLinkedNode node = map.get(key);
            //更新
            node.val = value;
            //将这个结点移动到尾巴
            moveByRead(node);
            return;
        }
        if (size == capacity) {
            removeByRead();
        }
        addByRead(new DoubleLinkedNode(key, value));
    }
}
