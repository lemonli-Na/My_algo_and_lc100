package DataStructures.LinkedList;

import java.util.Iterator;
import java.util.function.Consumer;

public class SinglyLinkedList<T> implements Iterable<Integer>{
    //记录头结点
    private Node head;
    //记录链表长度
    private int N;

    //结点类
    private class Node {
        //存储数据
        T data;
        //下一个结点
        Node next;

        public Node(T data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    public SinglyLinkedList() {
        //初始化头节点
        this.head = new Node(null, null);
        //初始化元素个数
        this.N = 0;
    }


    //清空链表
    public void clear() {
        head.next = null;
        this.N = 0;
    }

    //获取链表长度
    public int length() {
        return N;
    }

    //判断链表是否为空
    public boolean isEmpty() {
        return N == 0;
    }

    //遍历链表1
    public void loop1(Consumer<T> consumer){
        Node p = head;
        while(p!=null){
            consumer.accept(p.data);
            p = p.next;
        }
    }

    //遍历链表2
    public void loop2(Consumer<T> consumer){
        for (Node p = head; p != null; p = p.next) {
            consumer.accept(p.data);
        }
    }

    //迭代器遍历
    @Override
    public Iterator<Integer> iterator() {//这里Iterator没有static修饰
        //匿名内部类
        return new Iterator<Integer>() {
            @Override
            public boolean hasNext() {//是否有下一个元素
                return false;
            }

            @Override
            public Integer next() {//返回当前元素的值，并且指向下一个元素
                return null;
            }
        };
    }

    //向链表中添加元素t
    public void add(T t) {
        //找到当前最后一个结点
        Node n = head;
        while (n.next != null) {
            n = n.next;
        }
        //创建新结点，保存元素t
        Node newNode = new Node(t, null);
        //让最后一个结点指向新的结点
        n.next = newNode;
        //让元素个数+1
        N++;
    }

    //在指定位置i插入元素t
    public void insert(int i, T t) {
    //找到i位置前的一个结点
        Node pre = head;
        for (int index = 0; index <= i - 1; index++) {
            pre = pre.next;
        }
        //找到i位置的结点
        Node current = pre.next;
        //创建新的结点，并且新结点需要指向原来i位置的结点
        Node newNode = new Node(t, current);
        //原来位置的前一个位置的结点指向新结点
        pre.next = newNode;
        //元素个数+1
        N++;
    }

    //删除指定位置i处的元素，并且返回被删除的元素
    public T remove(int i) {
        //找到i位置的前一个结点
        Node front = this.head;
        for (int index = 0; front.next != null && index <= i; index++) {
            front = front.next;
        }
        if (i >= 0 && front.next != null) {
            T x = front.next.data;
            front.next = front.next.next;
            return x;
        }
        return null;
    }

    //查找元素t在链表中第一次出现的位置
    public int indexOf(T t) {
        //从头节点开始，依次找到每一个结点，取出data，与t比较，如果相同就找到了
        Node n = head;
        for (int i = 0; n.next != null; i++) {
            n = n.next;
            if (n.data.equals(t)) {
                return i;//返回索引
            }
        }
        return -1;
    }

    //头插入
    public void addFirst(T value) {
        //1,链表为空
        //head = new Node(value,null);
        //2,链表非空
        head = new Node(value, head);
    }

    //找尾巴
    private Node findLast() {
        if (head == null) {
            return null;
        }
        Node p;
        for (p = head; p.next != null; p = p.next) {

        }
        return p;
    }

    //尾插入
    public void addLast(T value) {
        Node last = findLast();
        if (last == null) {
            addFirst(value);
            return;
        }
        last.next = new Node(value, null);
    }

    //内部查找
    private Node findNode(int index) {
        int i = 0;
        for (Node p = head; p != null; p = p.next, i++) {
            if (i == index) {
                return p;
            }
        }
        return null;
    }

    //根据索引进行查找
    public T get(int i) {
        //通过循环从头结点开始往后找，一次找i次，就可以找到对应元素
        Node n = this.head.next;
        for (int index = 0; n != null && index < i; index++) {
            n = n.next;
        }
        return (i >= 0 && n != null) ? n.data : null;
    }
}


