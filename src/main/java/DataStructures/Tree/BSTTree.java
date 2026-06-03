package DataStructures.Tree;

public class BSTTree<K extends Comparable<K>,V> {
    BSTNode<K,V> root;
    public static class BSTNode<K,V>{
        K key;
        V value;
        BSTNode<K,V> left;
        BSTNode<K,V> right;

        public BSTNode(K key) {
            this.key = key;
        }

        public BSTNode(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public BSTNode(K key, V value, BSTNode<K,V> left, BSTNode<K,V> right) {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    //查询
    public V get(K key){
        return doGet(root, key);
    }
    public V doGet(BSTNode<K,V> node ,K key){
        //没找到
        if (node == null){
            return null;
        }
        //查找过程
        if (key.compareTo(node.key) < 0){//向左
            return doGet(node.left,key);
        }else if (key.compareTo(node.key) == 0){//找到了
            return node.value;
        }else {//向右
            return doGet(node.right,key);
        }
    }

    //找最小值
    public V getMin(BSTNode<K,V> node){
        return doGetMin(node);
    }
    public V doGetMin(BSTNode<K,V> node){
        if (node == null){
            return null;
        }
        if (node.left == null){
            return node.value;
        }
        return doGetMin(node.left);
    }

    //找最大值
    public V getMax(BSTNode<K,V> node){
        return doGetMax(node);
    }
    public V doGetMax(BSTNode<K,V> node){
        if (node == null){
            return null;
        }
        if (node.right == null){
            return node.value;
        }
        return doGetMax(node.right);
    }

    //新增，更新
    public void put(K key, V value){
        //查找过程
        BSTNode<K,V> node = root;
        BSTNode<K,V> parent = null;
        while (node != null){
            parent = node;
            if (key.compareTo(node.key) < 0){
                node = node.left;
            }else if(key.compareTo(node.key) > 0){
                node = node.right;
            }else{
                node.value = value;
                return;
            }
        }
        if (parent == null){
            root = new BSTNode<K,V>(key,value);
        }else{
            if (key.compareTo(parent.key) < 0){
                parent.left = new BSTNode<>(key, value);
            }else if(key.compareTo(parent.key) > 0){
                parent.right = new BSTNode<>(key, value);
            }
        }
    }

    //查找某个节点的前驱
    public V predecessor(K key){
        BSTNode<K, V> p = root;
        BSTNode<K,V> ancestorFromLeft = null;
        //先找到key节点
        while (p != null){
            if (key.compareTo(p.key) < 0){
                p = p.left;
            }else if(key.compareTo(p.key) > 0){
                //记录自左而来的祖先
                ancestorFromLeft = p;
                p = p.right;
            }else{
                break;
            }
        }
        //没找到的情况
        if (p == null){
            return null;
        }
        //节点的前驱节点是该节点左子树中的最大值，也就是在左子树中一直找右孩子
        if (p.left != null){
            return getMax(p.left);
        }else{//如果该节点没有左数，则他必须找到自左而来的祖先
            return ancestorFromLeft != null ? ancestorFromLeft.value : null;
        }
    }

    //查找某个节点的后继
    public V successor(K key){
        BSTNode<K, V> p = root;
        BSTNode<K,V> ancestorFromRight = null;
        //先找到key节点
        while (p != null){
            if (key.compareTo(p.key) < 0){
                //记录自右而来的祖先
                ancestorFromRight = p;
                p = p.left;
            } else if (key.compareTo(p.key) > 0) {
                p = p.right;
            }else {
                break;
            }
        }
        if (p == null){
            return null;
        }
        if (p.right != null){
            return getMin(p.right);
        }
        return ancestorFromRight != null ? ancestorFromRight.value : null;
    }

    //删除操作
    public V remove(K key){
        BSTNode<K,V> p = root;
        BSTNode<K,V> parent = null;
        //首先找到待删除结点key
        while(p != null){
            if (key.compareTo(p.key) < 0){
                parent = p;
                p = p.left;
            } else if (key.compareTo(p.key) > 0) {
                parent = p;
                p = p.right;
            }else{
                break;
            }
        }
        if (p == null){
            return null;
        }else{
            //执行删除操作
            if (p.left == null && p.right != null){//被删除节点只有右孩子
                shift(parent,p,p.right);
            }else if(p.left != null && p.right == null){//被删除节点只有左孩子
                shift(parent,p,p.left);
            }else if(p.left != null && p.right != null){//被删除节点没有孩子
                return p.value;
            }else{//被删除节点有两个孩子
                //找到其后继节点，让后继节点顶上去
                BSTNode<K,V> s = p.right;
                BSTNode<K,V> sParent = p;
                while(s.left != null){
                    sParent = s;
                    s = s.left;
                }
                if (sParent != p){
                    shift(sParent,s,s.right);
                    s.right = p.right;
                }
                shift(parent,p,s);
                s.left = p.left;
            }
            return p.value;
        }
    }
    //删除后的托孤操作
    private void shift(BSTNode<K,V> parent,BSTNode<K,V> deleted,BSTNode<K,V> child){
        if (parent == null){//如果被删除节点没有父亲，则我们删的是根节点，让孩子让位
            root = child;
        }else if(deleted == parent.left){//如果被删除节点是父亲的左孩子，让被删除节点的孩子上位
            parent.left = child;
        }else{//如果被删除节点是父亲的右孩子，让被删除节点的孩子上位
            parent.right = child;
        }
    }


}
