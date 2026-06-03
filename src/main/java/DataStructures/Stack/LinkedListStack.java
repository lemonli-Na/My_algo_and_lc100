package DataStructures.Stack;
//类似与将子弹压入弹匣的过程
//后进先出
//栈的递归算法
import java.util.Iterator;

public final class LinkedListStack<E> implements Stack<E>,Iterable<E> {

    //定义栈的容量
    private int capacity;
    //定义栈中元素的个数
    private int size;
    //定义头节点
    private Node<E> head = new Node<>(null,null);

    public LinkedListStack(int capacity) {
        this.capacity = capacity;
    }

    public LinkedListStack() {

    }

    @Override
    //从顶部压入元素
    public boolean push(E value) {
        if(isFull()){//判断，如果栈已经满了，那么返回添加失败
            return false;
        }
        //其实本质上就是头插法，创建一个新的结点，赋值给头节点的后一个结点
        head.next = new Node<>(value,head.next);
        size++;
        return true;
    }

    @Override
    //从顶部移除元素
    public E pop() {
        if (isEmpty()){
            return null;
        }
        Node<E> first = head.next;//首先找到第一个结点
        head.next = first.next;//头结点指向第一个结点的后继结点，就跳过了第一个结点，完成了第一个结点的删除
        size--;
        return first.value;//返回第一个结点的值
    }

    @Override
    //返回栈顶元素，不删除
    public E peak() {
        if (isEmpty()){
            return null;
        }
        Node<E> first = head.next;//找到第一个结点
        return first.value;//并且返回栈顶元素
    }

    @Override
    public boolean isEmpty() {
        return head.next == null;//或者可以写成return size == 0
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }

    @Override
    //迭代器
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> p = head.next;
            @Override
            public boolean hasNext() {
                return p != null;
            }

            @Override
            public E next() {
                E value = p.value;
                p = p.next;
                return value;
            }
        };
    }

    static class Node<E>{
        E value;
        Node<E> next;

        public Node(E value,Node<E> next){
            this.value = value;
            this.next = next;
        }
    }
}
