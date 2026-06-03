package DataStructures.Array;

import java.util.Iterator;
import java.util.function.Consumer;

//动态数组代码实现
public class DynamicArray implements Iterable<Integer>{
    //思考数组具有什么属性？？？
    public int size = 0;//大小，多少个元素//也可以理解为尾部指针
    public int capacity = 16;//容量，字节数
    public int[] array = new int[capacity];

    //尾部添加元素
    public void addLast(int element){
        //array[size] = element;
        //size++;
        add(size,element);//这个是调用下面的插入方法
    }

    //插入元素
    public void add(int index,int element){
        if (index >= 0 && index < size) {
            System.arraycopy(array, index, array, index + 1, size - element);
            //arraycopy方法可以实现数组的拷贝移动
            //其中的参数分别为，(拷贝什么数组，从哪里开始拷贝，拷贝到哪个数组，拷贝到那个数组的哪个位置，一共拷贝多长的元素)
            array[index] = element;
            size++;
        }else if (index == size){//尾部添加元素
            array[index] = element;
            size++;
        }
    }

    //获取元素
    public int get(int index){
        return array[index];
    }

    //遍历元素1
    //使用函数表达式的形式遍历
    //可以实现打印以外的功能
    public void foreach(Consumer<Integer> consumer){
        for (int i = 0; i < size; i++) {
            consumer.accept(array[i]);
        }
    }

    //遍历元素2
    //迭代器遍历
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            int i = 0;
            //有没有下一个元素
            @Override
            public boolean hasNext() {
                return i<size;
            }

            //返回当前元素，并且移动到下一个元素
            @Override
            public Integer next() {
                return array[i++];
            }
        };
    }

    //删除元素
    public int remove(int index){
        int removed = array[index];
        if (index < size-1) {
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        size--;
        return removed;
    }
}
