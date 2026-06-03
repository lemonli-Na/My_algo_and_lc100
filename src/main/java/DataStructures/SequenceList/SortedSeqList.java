package DataStructures.SequenceList;

public class SortedSeqList<T extends Comparable<? super T>> extends SeqList {
    public SortedSeqList() {
        super();
    }

    public SortedSeqList(int length) {
        super(length);
    }

    public SortedSeqList(T[] value) {
        super(value.length);
        for (T t : value) {
            this.insert(t);
        }
    }

    //排序顺序表只对插入操作进行修改
    public int insert(T x) {
        //定义指针，并且对指针初始化
        int i = 0;
        //如果元素是空表，或者元素比最后一个元素还要大，那么对该元素进行尾插入
        if (this.isEmpty() || x.compareTo((T) this.get(this.n - 1)) > 0) {
            i = this.n;
        } else {
            //如果元素不是空表，并且元素比第一个元素大，那么插入位置的指针向后移动，当插入元素小于该元素时，调用插入方法
            while (i < this.n && x.compareTo((T) this.get(i)) > 0){
                i++;
            }
            super.insert(i,x);
        }
        //返回插入位置
        return i;
    }
}

