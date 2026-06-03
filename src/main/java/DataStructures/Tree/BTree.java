package DataStructures.Tree;

import java.util.Arrays;

/*
 * B树
 * B树的特性：
 * 度degree：指一个节点有多少孩子
 * 阶order：指孩子数目的上限
 *
 * 1，每个节点最多有m个孩子，m是树的阶。
 * 2，如果根节点不是叶子节点，那么根节点至少有2个孩子。
 * 3，所有的叶子节点都在同一层
 * 4，每个非根节点至少有ceil(m/2)个孩子，其中ceil(x)表示不小于x的最小整数。
 * 5，每个非叶子节点由n个关键字和n+1个叶子节点组成。
 */
public class BTree {
    public static class BTreeNode{
        int[] keys;//关键字
        BTreeNode[] children;//孩子
        int keyNumber;//有效关键字数目
        boolean leaf = true;//是否是叶子节点
        int t;//最小度数

        public BTreeNode(int t){
            this.t = t;
            this.children = new BTreeNode[2*t];
            this.keys = new int[2*t-1];
        }

        @Override
        public String toString(){
            return Arrays.toString(Arrays.copyOf(this.keys, this.keyNumber));
        }

        //多路查找
        BTreeNode get(int key) {
            int i = 0;
            while (i < this.keyNumber) {
                if (keys[i] == key) {
                    return this;
                }
                if (keys[i] > key) {
                    break;
                }
                i++;
            }
            //执行到这里时 keys[i] > key 或 i == keyNumber
            if (leaf){
                return null;
            }else{
                return children[i].get(key);
            }
        }

        //向keys数组的指定索引处插入key
        void insertKey(int key,int index){
            //将待插入位置后面的元素全部向后移动一位，空出index索引
            System.arraycopy(this.keys,index,this.keys,index+1,this.keyNumber-index);
            this.keys[index] = key;
            this.keyNumber++;
        }

        //向children指定索引index处插入child
        void insertChild(BTreeNode child,int index){
            System.arraycopy(this.children,index,this.children,index+1,this.keyNumber-index);
            this.children[index] = child;
        }

        //删除指定index处的key
        public int removeKey(int index){
            int t = keys[index];
            System.arraycopy(this.keys,index+1,this.keys,index,--this.keyNumber-index);
            return t;
        }

        //移除最左边的key
        int removeLeftmostKey(){
            return removeKey(0);
        }

        //移除最右边的key
        int removeRightmostKey(){
            return removeKey(this.keys.length-1);
        }

        //移除指定 index 处的 child
        BTreeNode removeChild(int index){
            return children[removeKey(index)];
        }

        //移除最左边的child
        BTreeNode removeLeftmostChild(){return removeChild(0);}

        //移除最右边的child
        BTreeNode removeRightmostChild(){return removeChild(keyNumber);}

        //index孩子处左边的兄弟
        BTreeNode childLeftBrother(int index){return index > 0 ? children[index - 1] : null;}

        //index孩子处右边的兄弟
        BTreeNode childRightBrother(int index){return index == keyNumber ? null : children[index + 1];}

        //复刻当前节点的所有key和child到target
        void moveToTarget(BTreeNode target){
            int start = target.keyNumber;
            if (!leaf){
                for (int i = 0; i<=keyNumber; i++){
                    target.children[start + i] = children[i];
                }
            }
            for (int i = 0; i < keyNumber; i++){
                target.keys[target.keyNumber++] = keys[i];
            }
        }
    }
    BTreeNode root;
    int t;//树节点中的最小度数
    int MIN_KEY_NUMBER;
    int MAX_KEY_NUMBER;

    public BTree(){
        this.t = 2;
    }

    public BTree(int t){
        this.t = t;
        root = new BTreeNode(t);
        MIN_KEY_NUMBER = t - 1;
        MAX_KEY_NUMBER = 2 * t - 1;
    }

    //是否存在
    public boolean contains(int key){
        return root.get(key) != null;
    }

    //新增操作
    public void put(int key){
        doPut(root,key,null,0);
    }
    public void doPut(BTreeNode node, int key, BTreeNode parent,int index){
        int i = 0;
        while(i < node.keyNumber){
            if (node.keys[i] == key){
                //执行更新逻辑
                return;
            }
            if (node.keys[i] > key){
                //此时i是我们的插入位置
                break;
            }
            i++;
        }
        if (node.leaf){
            node.insertKey(key,i);

        }else{
            doPut(node.children[i],key,node,i);
        }
        if (node.keyNumber == MAX_KEY_NUMBER){
            split(node,parent,index);
        }
    }
    //分裂
    private void split(BTreeNode oldLeft, BTreeNode parent, int index){
        /*
                 5               2|5
                / \     =》     / | \
           1|2|3   6           1  3  6
         */
        //分裂的是根节点
        if (parent == null){
            BTreeNode newRoot = new BTreeNode(t);
            newRoot.leaf = false;
            newRoot.insertChild(oldLeft,0);
            parent = newRoot;
        }
        //创建一个新的节点，把原来的节点t之后的key和child移动到right节点中
        BTreeNode newRight = new BTreeNode(t);
        newRight.leaf = oldLeft.leaf;
        System.arraycopy(oldLeft.keys, t, newRight.keys, 0, t - 1);
        if (!oldLeft.leaf){
            //如果不是叶子节点，需要带着孩子一起移动
            System.arraycopy(oldLeft.children, t, newRight.children, 0, t - 1);
        }
        newRight.keyNumber = t - 1;
        oldLeft.keyNumber = t - 1;
        //中间的key插入到父节点
        int mid = oldLeft.keys[t - 1];
        parent.insertKey(mid,index);
        //新增节点作为孩子插入到父节点
        parent.insertChild(newRight,index + 1);
    }

    //删除操作
    public void remove(int key){
        doRemove(null, root, 0, key);
    }
    private void doRemove(BTreeNode parent,BTreeNode node,int index, int key){
        int i = 0;
        while(i < node.keyNumber){
            if (node.keys[i] == key){
                break;
            }
            i++;
        }
        // i找到了：代表待删除key的索引
        // i没找到：到第i个孩子中继续查找

        //删除节点是叶子节点
        if (node.leaf){
            if (!found(node,key,i)){//没找到
                return;
            }else{//找到了
                node.removeKey(i);
            }
        }else{//删除节点不是叶子节点
            if (!found(node,key,i)){//没找到
                //到孩子中继续查找
                doRemove(node,node.children[i],i,key);
            }else{//找到了
                //于红黑树和avl树一样，当我们找到了待删除节点是非叶子节点时，不能直接删除，先要用它的后继节点替换
                //寻找后继节点，在右孩子中一直遍历其左子树
                BTreeNode s = node.children[i + 1];
                while(!s.leaf){
                    s = s.children[0];
                }
                //后继
                int skey = s.keys[0];
                //替换待删除节点
                node.keys[i] = skey;
                //递归的删除后继节点
                doRemove(node, node.children[i + 1], i+1, skey);
            }
        }
        //判断key的数目是否小于下限
        if (node.keyNumber < MIN_KEY_NUMBER){
            //调整平衡
            balance(parent,node,index);
        }
    }
    //平衡调整方法
    private void balance(BTreeNode parent, BTreeNode x,int i){
        //根节点需要调整
        if (x == root){
            if (root.keyNumber == 0 && root.children[0] != null){
                root = root.children[0];
            }
            return;
        }
        BTreeNode left = parent.childLeftBrother(i);
        BTreeNode right = parent.childRightBrother(i);
        //右边需要调整，但是左边富裕，右旋操作
        if (left != null && left.keyNumber > MAX_KEY_NUMBER){
            x.insertKey(parent.keys[i - 1],0);
            if (!left.leaf){
                x.insertChild(left.removeRightmostChild(),0);
            }
            parent.keys[i - 1] = left.removeRightmostKey();
            return;
        }
        //左边需要调整，但是右边富裕，左旋操作
        if (right != null && right.keyNumber > MAX_KEY_NUMBER){
            x.insertKey(parent.keys[i],x.keyNumber);
            if (!right.leaf){
                x.insertChild(right.removeLeftmostChild(),x.keyNumber + 1);
            }
            parent.keys[i] = right.removeLeftmostKey();
            return;
        }
        //两边都不富裕，合并操作
        if(left != null){
            //向左兄弟合并
            parent.removeChild(i);
            left.insertKey(parent.removeKey(i-1),left.keyNumber);
            x.moveToTarget(left);
        }else{
            //向自己合并
            parent.removeChild(i+1);
            x.insertKey(parent.removeKey(i),x.keyNumber);
            right.moveToTarget(x);
        }

    }
    private boolean found(BTreeNode node, int key, int i){
        return i < node.keyNumber && node.keys[i] == key;
    }
}