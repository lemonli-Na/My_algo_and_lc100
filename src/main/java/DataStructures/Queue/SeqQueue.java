package DataStructures.Queue;

//顺序循环队列类，最终类，实现队列接口，T表示数据元素的数据类型
public final class SeqQueue<T> implements Queue<T> {
    //存储队列数据元素的数组
    private Object[] element;

    //front、rear分别为队列头尾下标
    private int front, rear;

    //指定数组的最小值
    private static final int MIN_CAPACITY = 16;

    //构造空队列，length指定数组容量
    public SeqQueue(int length) {
        if (length < MIN_CAPACITY) {
            //设置长度的最小值
            length = MIN_CAPACITY;
            //构造数组
            this.element = new Object[length];
            //初始化头尾指针
            this.front = this.rear = 0;
        }
    }

    //空参构造
    public SeqQueue() {
        this(MIN_CAPACITY);
    }

    //判断队列是否为空
    public boolean isEmpty() {
        //如果头指针与尾指针重合，那么队列为空，返回true
        return this.front == this.rear;
    }

    //判断队列是否已满
    public boolean isFull() {
        //数组下标计算
        //（当前位置+向前走的步数）%数组长度
        return this.front == (this.rear + 1) % this.element.length;
    }

    //向队列尾部添加元素
    public boolean offer(T x) {
        //合法性判断，空值不允许入队列
        if (x == null) {
            return false;
        }
        //若队列已满则扩容
        if (this.isFull()) {
            Object[] temp = this.element;
            //重新申请一个容量更大的数组
            this.element = new Object[temp.length * 2];
            int j = 0;
            //按照队列元素次序复制数组元素到新的更大的数组
            for (int i = this.front; i != this.rear; i = (i + 1) % temp.length) {
                this.element[j++] = temp[i];
                this.front = 0;
                this.rear = j;
            }
        }
        //将当前元素存入尾指针位置
        this.element[this.rear] = x;
        //尾指针后移一位
        this.rear = (this.rear + 1) % this.element.length;
        return true;
    }

    //返回头部元素，不删除
    public T peak() {
        //这个表达式表示（队列是空吗，如果是空那么返回null，如果不是空返回该元素）
        return this.isEmpty() ? null : (T) this.element[this.front];
    }

    //元素出队列
    public T poll() {
        //判断合法性，如果队列为空，返回null
        if (this.isEmpty()) {
            return null;
        }
        //将头步元素存入临时变量
        T temp = (T) this.element[this.front];
        //删除头部元素，元素索引＋1与长度取余，画个图就能理解
        this.front = (this.front + 1) % this.element.length;
        return temp;
    }
}
