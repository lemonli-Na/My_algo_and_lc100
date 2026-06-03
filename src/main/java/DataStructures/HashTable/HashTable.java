package DataStructures.HashTable;
/**
 * <p>DataStructures.哈希表</p>
 * <p>给每份数据分配一个编号，放入表格</p>
 * <p>建立编号与表格索引的关系，将来就可以通过编号快速查找数据</p>
 * <li>理想情况编号当唯一，数组能容纳所有数据</li>
 * <li>现实情况不能为了容纳所有数据造一个超大的数组，编号也有可能重复</li>
 * <p>解决</p>
 * <li>有限长度的数组，以拉链方式存储数据</li>
 * <li>允许编号适当重复，通过数据自身来进行区分</li>
 */
public class HashTable {
    //节点类
    static class Entry {
        int hash;//哈希码
        Object key;//键
        Object value;//值
        Entry next;//下一个节点

        public Entry(int hash, Object key, Object value) {
            this.hash = hash;
            this.key = key;
            this.value = value;
        }
    }
    //数组的长度是2的n次方，方便进行位运算
    //hash%数组长度 等价于 hash&(数组长度-1)
    //位运算比求模运算性能得到了提升
    Entry[] table = new Entry[16];//存储数据的数组
    int size = 0;//存储数据的个数
    //定义负载因子，元素个数超过16*0.75=12时，扩容
    float loadFactor = 0.75f;
    //定义阈值
    int threshold = (int)(loadFactor * table.length);

    //根据hash码获取value
    Object get(int hash, Object key) {
        //得到数组索引
        int idx = hash & (table.length - 1);
        //如果有的位置没有数据，需要排除
        if (table[idx] == null){
            return null;
        }
        //获取值之后作为链表头，循环查找
        Entry p = table[idx];
        while(p != null){
            if (p.key.equals(key)){
                return p.value;
            }
            p = p.next;
        }
        return null;
    }

    //向hash表存入新key-value,如果key重复，则更新value
    void put(int hash, Object key, Object value) {
        int idx = hash & (table.length - 1);
        //表中有空位的时候，我们将值放入空位
        if (table[idx] == null){
            table[idx] = new Entry(hash, key, value);
            //size++;
        } else {//如果没有空位，则需要遍历查找是否有重复的key
            Entry p = table[idx];
            while(true){
                if (p.key.equals(key)){
                    p.value = value;//value更新
                    return;
                }
                //当我们全部遍历完成之后，退出循环
                if (p.next == null){
                    break;
                }
                p = p.next;
            }
            //当我们遍历完之后既没有空位，也没有重复的位置，则将值放入链表尾部
            p.next = new Entry(hash, key, value);
            //size++;
        }
        size++;
        if(size > threshold){
            resize();
        }
    }

    //根据hash码删除，返回删除的value
    Object remove(int hash, Object key) {
        int idx = hash & (table.length - 1);
        //如果索引处没有数据，则直接返回null
        if (table[idx] == null){
            return null;
        }
        //索引处有数据，找到索引前一个结点
        Entry p = table[idx];
        //前结点置空
        Entry prev = null;
        while(p!=null){
            if (p.key.equals(key)){
                //删除操作
                //删除头节点
                if (prev == null){
                    table[idx] = p.next;
                } else {
                    prev.next = p.next;
                }
                size--;
                return p.value;
            }
            prev = p;
            p = p.next;
        }
        return null;
    }

    //扩容操作
    private void resize() {
        //这个是位运算，table.length << 1 等价于 table.length * 2
        Entry[] newTable = new Entry[table.length << 1];
        for(int i = 0; i < table.length; i++){
            Entry p = table[i];//拿到每个链表头
            if(p != null){
                //拆分链表，移动到新数组
                //旧数组中最多拆成新数组的两个链表
                //hash & table.length == 0的为一组
                //hash & table.length != 0的为一组
                Entry a = null;
                Entry b = null;
                Entry aHead = null;
                Entry bHead = null;
                while(p != null){
                    if((p.hash & table.length) == 0){
                        if (a != null){
                            a.next = p;
                        } else {
                            aHead = p;
                        }
                        //分配到a
                        //起始就是a指向的第一个节点
                        a = p;
                    } else {
                        if (b != null){
                            b.next = p;
                        } else {
                            bHead = p;
                        }
                        //分配到b
                        b = p;
                    }
                    p = p.next;
                }

                if (a != null){
                    a.next = null;
                    newTable[i] = aHead;
                }
                if (b != null){
                    b.next = null;
                    newTable[i + table.length] = bHead;
                }
            }
        }
        table = newTable;
        //再次计算阈值
        threshold = (int)(loadFactor * table.length);
    }
}
