package DataStructures.Queue;

public interface Queue<E>{
    //向队列的尾部插入值
    boolean offer(E value);

    //从队列的头部获取值,并且移除
    E poll();

    //从队列的头部获取值，不移除
    E peak();

    //检查队列是否为空
    boolean isEmpty();

    //检查队列是否已满
    boolean isFull();
}
