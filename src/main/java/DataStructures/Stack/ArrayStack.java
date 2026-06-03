package DataStructures.Stack;
import java.util.Iterator;
public class ArrayStack<E> implements Stack<E> , Iterable<E> {

    private E[] array;
    private int top;//栈顶指针

    @SuppressWarnings("all")
    public ArrayStack(int capacity) {
        this.array = (E[]) new Object[capacity];
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int p = top;
            @Override
            public boolean hasNext() {
                return p>0;
            }

            @Override
            public E next() {
                E value = array[p-1];
                p--;
                return value;
            }
        };
    }

    @Override
    public boolean push(E value) {
        if (isFull()){
            return false;
        }
        array[top] = value;//记录栈顶元素
        top++;
        return true;
    }

    @Override
    public E pop() {
        if (isEmpty()){
            return null;
        }
        E value = array[top-1];//弹出元素，元素会前移，相对与top指针来说是，top是后移的，因此top-1才是栈顶元素
        top--;
        return value;
    }

    @Override
    public E peak() {
        if (isEmpty()){
            return null;
        }
        E value = array[top-1];
        return value;
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public boolean isFull() {
        return top == array.length;
    }
}
