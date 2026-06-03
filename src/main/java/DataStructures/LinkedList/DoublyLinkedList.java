package DataStructures.LinkedList;

import java.util.Iterator;

//双链表
public class DoublyLinkedList implements Iterable<Integer>{

    static class Node{
        Node prev;//上一个结点的指针
        int value;//值
        Node next;//下一个结点的指针

        public Node(Node prev, int value, Node next) {
            this.prev = prev;
            this.value = value;
            this.next = next;
        }
    }

    private Node head;//头节点
    private Node tail;//尾结点

    public DoublyLinkedList(){
        head = new Node(null,666,null);
        tail = new Node(null,888,null);
        head.next = tail;
        tail.prev = head;
    }
//定义链表的索引
    private Node findNode(int index){
        int i = -1;
        for (Node p = head;p != tail;p = p.next,i++) {
            if (i == index){
                return p;
            }
        }
        return null;
    }

    public void addFirst(int value){

    }
    public void removeFirst(){

    }

    //头插入
    public void addLast(int value){
        Node last = tail.prev;
        Node added = new Node(last,value,tail);
        last.next = added;
        last.prev = added;
    }

    //尾删除
    public void removeLast(){
        Node removed = tail.prev;
        if (removed == head){
            throw illegalIndex(0);
        }
        Node prev = removed.prev;
        prev.next = tail;
        tail.prev = prev;
    }

    //插入算法
    public void insert(int index,int value){
        Node prev = findNode(index - 1);
        if (prev == null){
            throw illegalIndex(index);
        }
        Node next = prev.next;
        Node inserted = new Node(prev,value,next);
        prev.next = inserted;
        next.prev = inserted;
    }

    //删除算法
    public void remove(int index){
        //第一步找到待删除元素的上一个元素和下一个元素
        Node prev = findNode(index - 1);//这里我们找到了待删除元素的上一个结点，把它命名为prev
        if (prev == null){
            throw illegalIndex(index);
        }
        Node removed = prev.next;//prev.next我们就拿到了待删除元素，把它命名为removed
        if (removed == tail){
            throw illegalIndex(index);
        }
        Node next = removed.next;//removed.next我们就拿到了待删除元素的后一个元素，把它命名为next

        prev.next = next;//待删除元素的前一个结点指向待删除元素的后一个结点
        next.prev = prev;//待删除元素的后一个结点指向待删除元素的前一个结点
    }
    private IllegalArgumentException illegalIndex(int index){
        return new IllegalArgumentException(String.format("index [%d] 不合法",index));
    }

    @Override
    public Iterator<Integer> iterator(){
        return new Iterator<Integer>() {
            Node p = head.next;
            @Override
            public boolean hasNext() {
                return p != tail;
            }

            @Override
            public Integer next() {
                int value = p.value;
                p = p.next;
                return value;
            }
        };
    }
}
