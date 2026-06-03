package DataStructures.Heap;

/*
大顶堆
父节点的值大于等于子节点的值
 */
public class MaxHeap {
    int[] array;
    int size;

    public MaxHeap(int capacity) {
        this.array = new int[capacity];
    }
    public MaxHeap(int[] array) {
        this.array = array;
        this.size = array.length;
        heapify();
    }
    //建堆
    //弗洛伊德建堆算法
    private void heapify(){
        //找到最后一个非叶子节点（这是总结的公式）
        int lastNonLeafIndex = size / 2 - 1;
        //从最后一个非叶子节点开始，从下往上进行调整
        for (int i = lastNonLeafIndex; i >= 0; i--) {
            down(i);
        }
    }
    //下潜
    private void down(int parent){
        int left = parent*2 + 1;
        int right = parent*2 + 2;
        int max =  parent;
        if (left < size && array[left] > array[max]){
            max = left;
        }
        if (right < size && array[right] > array[max]){
            max = right;
        }
        if (max != parent){ //找到了一个更大的孩子
            swap(max,parent);
            down(max);
        }
    }

    //删除指定位置的元素
    public int remove(int index){
        int deleted = array[index];
        swap(index,size-1);
        size--;
        down(index);
        return deleted;
    }

    //尾部添加元素
    public void offer(int value){

    }

    //获取堆顶元素
    public int peek(){
        if (size == 0){
            throw  new IllegalArgumentException("堆为空");
        }
        return array[0];
    }

    //弹出堆顶元素
    public int poll(){
        int top =  array[0];
        swap(0,size);
        size--;
        down(0);
        return top;
    }

    //交换元素
    private void swap(int i, int j){
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
