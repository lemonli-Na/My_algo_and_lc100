package DataStructures.Stack;

public interface Stack<E> {
    //向栈顶压入元素
    boolean push(E value);

    //从栈的顶部弹出元素，元素出栈
    E pop();

    //返回栈顶元素不弹出，取栈顶元素
    E peak();

    //判断栈是否为空
    boolean isEmpty();

    //判断栈是否已满
    boolean isFull();
}
