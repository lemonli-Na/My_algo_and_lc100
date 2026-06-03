package DataStructures.Queue;

import java.util.Iterator;

//用环形单链表实现队列
public class LinkedListQueue<E> implements Queue<E>,Iterable<E>{
    private static class Node<E>{
        E value;
        Node<E> next;

        public Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }

    Node<E> head = new Node<>(null,null);
    Node<E> tail = head;
    private int size;//结点数
    private int capacity = Integer.MAX_VALUE;//容量

    public LinkedListQueue(int capacity) {
        this.capacity = capacity;
        tail.next = head;
    }

    public LinkedListQueue(){
        tail.next = head;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> p = head.next;
            @Override
            public boolean hasNext() {//判断是否有值
                return p != head;
            }
            @Override
            public E next() {//提取该位置的元素，然后移动位置
                E value = p.value;
                p = p.next;
                return value;
            }
        };
    }

    @Override//尾部插入
    public boolean offer(E value) {
        if (size == capacity){
            return false;
        }
        Node<E> added = new Node<>(value,head);
        tail.next = added;
        tail = added;
        size++;
        return true;
    }

    @Override
    public E poll() {
        if (isEmpty()){
            return null;
        }
        Node<E> first = head.next;
        head.next = first.next;
        if (first == tail){
            tail = head;
        }
        size--;
        return first.value;
    }

    @Override
    public E peak() {
        if (isEmpty()){
            return null;
        }
        return head.next.value;
    }

    @Override
    public boolean isEmpty() {
        return head == tail;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }
    public int size(){
        return size;
    }
}
