package DataStructures.SequenceList;

import java.util.NoSuchElementException;

/**
 * 顺序表类，实现了基本的线性表操作
 */
public class SeqList<T> implements Iterable<T> {
    protected int n;                  // 实际元素个数
    protected Object[] element;       // 存储元素的数组
    private static final int MIN_CAPACITY = 16; // 最小容量

    /**
     * 构造指定长度的顺序表
     */
    public SeqList(int length) {
        if (length < MIN_CAPACITY) {length = MIN_CAPACITY;}
        this.element = new Object[MIN_CAPACITY];
        this.n = 0;
    }

    /**
     * 默认构造函数
     */
    public SeqList() {
        this(MIN_CAPACITY);
    }

    /**
     * 使用数组值构造顺序表
     */
    public SeqList(T[] values) {
        this(values.length * 2);
        for (T value : values)
            if (value != null)
                this.element[this.n++] = value;
    }

    /**
     * 判断顺序表是否为空
     */
    public boolean isEmpty() {
        return this.n == 0;
    }

    /**
     * 获取顺序表大小
     */
    public int size() {
        return this.n;
    }

    /**
     * 获取指定位置的元素
     */
    @SuppressWarnings("unchecked")
    public T get(int i) {
        if (i >= 0 && i < this.n){
            return (T) this.element[i];
        }
        return null;
    }

    /**
     * 设置指定位置的元素
     */
    public void set(int i, T x) {
        if (x == null) {
            throw new NullPointerException("x==null");
        }
        if (i >= 0 && i < this.n) {
            this.element[i] = x;
        } else {
            throw new IndexOutOfBoundsException(i + "");
        }
    }

    /**
     * 在指定位置插入元素
     */
    public void insert(int i, T x) {
        if (x == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i > this.n) {
            i = this.n;
        }

        Object[] source = this.element;
        if (this.n == element.length) {
            this.element = new Object[source.length * 2];
            System.arraycopy(source, 0, this.element, 0, i);
        }
        System.arraycopy(source, i, this.element, i + 1, this.n - i);
        this.element[i] = x;
        this.n++;
    }

    /**
     * 在末尾插入元素
     */
    public void insert(T x) {
        this.insert(this.n, x);
    }

    /**
     * 删除指定位置的元素
     */
    @SuppressWarnings("unchecked")
    public void remove(int i) {
        if (i >= 0 && i < this.n) {
            T x = (T) this.element[i];
            for (int j = i; j < this.n - 1; j++){
                this.element[j] = this.element[j + 1];
            }
            this.element[this.n - 1] = null;
            this.n--;
        }
    }

    /**
     * 清空顺序表
     */
    public void clear(){
        this.n = 0;
    }

    /**
     * 拷贝构造函数
     */
    public SeqList(SeqList<? extends T> list) {
        this.copy(list);
    }

    /**
     * 复制另一个顺序表的内容
     */
    public void copy(SeqList<? extends T> list) {
        this.element = new Object[list.element.length];
        if (list.n >= 0) System.arraycopy(list.element, 0, this.element, 0, list.n);
        this.n = list.n;
    }

    /**
     * 比较两个顺序表是否相等
     */
    @Override
    @SuppressWarnings("unchecked")
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj instanceof SeqList<?>) {
            SeqList<T> list = (SeqList<T>) obj;
            if (this.n == list.n) {
                for (int i = 0; i < this.n; i++)
                    if (!(this.element[i].equals(list.element[i])))
                        return false;
                return true;
            }
        }
        return false;
    }

    /**
     * 添加另一个顺序表的所有元素
     */
    public void addAll(SeqList<? extends T> list) {
        for (int i = 0; i < list.n; i++)
            this.insert(list.get(i));
    }

    /**
     * 合并两个顺序表
     */
    public SeqList<T> union(SeqList<? extends T> list) {
        SeqList<T> result = new SeqList<T>(this);
        result.addAll(list);
        return result;
    }

    /**
     * 获取子表
     */
    SeqList<T> subList(int begin, int end) {
        SeqList<T> list = new SeqList<T>();
        for (int i = begin; i < end; i++)
            list.insert(this.get(i));
        return list;
    }

    /**
     * 获取迭代器
     */
    @Override
    public java.util.Iterator<T> iterator() {
        return new SeqIterator();
    }

    /**
     * 内部迭代器类
     */
    private class SeqIterator implements java.util.Iterator<T> {
        int index = -1, succ = 0;

        @Override
        public boolean hasNext() {
            return this.succ < SeqList.this.n;
        }

        @Override
        public T next() {
            T value = SeqList.this.get(this.succ);
            if (value != null) {
                this.index = this.succ++;
                return value;
            }
            throw new NoSuchElementException();
        }

        @Override
        public void remove() {
            if (this.index >= 0 && this.index < SeqList.this.n) {
                SeqList.this.remove(this.index);
                if (this.succ > 0)
                    this.succ--;
                this.index = -1;
            } else throw new IllegalStateException();
        }
    }

    /**
     * 获取列表迭代器
     */
    public java.util.ListIterator<T> listIterator() {
        return new SeqListIterator(0);
    }

    /**
     * 在指定位置获取列表迭代器
     */
    public java.util.ListIterator<T> listIterator(final int index) {
        if (index >= 0 && index < this.n)
            return new SeqListIterator(index);
        else throw new IndexOutOfBoundsException("Index: " + index);
    }

    /**
     * 内部列表迭代器类
     */
    private class SeqListIterator extends SeqIterator implements java.util.ListIterator<T> {
        public SeqListIterator(int index) {
            this.succ = index;
        }

        @Override
        public boolean hasPrevious() {
            return this.succ != 0;
        }

        @Override
        public T previous() {
            T value = SeqList.this.get(this.succ - 1);
            if (value != null) {
                this.index = this.succ--;
                return value;
            }
            throw new NoSuchElementException();
        }

        @Override
        public int nextIndex() {
            return this.succ;
        }

        @Override
        public int previousIndex() {
            return this.succ - 1;
        }

        @Override
        public void set(T x) {
            if (this.index >= 0 && this.index < SeqList.this.n)
                SeqList.this.set(this.index, x);
            else throw new IllegalStateException();
        }

        @Override
        public void add(T x) {
            SeqList.this.insert(this.succ, x);
            this.succ++;
        }
    }

    /**
     * 返回顺序表的字符串表示
     */
    @Override
    public String toString() {
        StringBuilder str = new StringBuilder("(");
        if (this.n > 0)
            str.append(this.element[0].toString());
        for (int i = 1; i < this.n; i++)
            str.append(",").append(this.element[i].toString());
        return str + ") ";
    }

    /**
     * 反向输出顺序表的字符串表示
     */
    public String toPreviousString() {
        StringBuilder str = new StringBuilder("(");
        if (this.n > 0)
            str.append(this.element[this.n - 1].toString());
        for (int i = this.n - 2; i >= 0; i--)
            str.append(",").append(this.element[i].toString());
        return str + ") ";
    }
}