package DataStructures.Tree;

/*
 * 红黑树特点
 * 1. 每个节点或者是红色，或者是黑色
 * 2. 根节点是黑色的
 * 3. 每个叶子节点（NIL）是黑色的
 * 4. 如果一个节点是红色的，那么它的子节点必须是黑色的
 * 5. 从任意节点到其每个叶子节点的所有路径都包含相同数目的黑色节点
 */
public class RedBlackTree {
    enum Color {
        RED, BLACK
    }

    //节点类
    private Node root;
    private static class Node{
        int key;
        Object value;
        Color color =  Color.RED;
        Node left, right, parent;

        public Node(int key, Object value) {
            this.key = key;
            this.value = value;
        }

        //判断是否是左孩子
        private boolean isLeftChild(){
            return parent != null && parent.left == this;
        }

        //判断是否是右孩子
        private boolean isRightChild(){
            return parent != null && parent.right == this;
        }

        //寻找父节点的兄弟节点
        Node uncle(){
            if (parent == null || parent.parent ==null){
                return null;
            }
            if (parent.isLeftChild()){
                return parent.parent.right;
            }
            if (parent.isRightChild()){
                return parent.parent.left;
            }
            return null;
        }

        //寻找当前节点的兄弟节点
        Node brother(){
            if (parent == null){
                return null;
            }
            if (this.isLeftChild()){
                return parent.right;
            }
            if (this.isRightChild()){
                return parent.left;
            }
            return null;
        }
    }

    //判断当前节点的颜色
    boolean isRed(Node node){
        return node != null && node.color == Color.RED;
    }
    boolean isBlack(Node node){
        return node == null || node.color == Color.BLACK;
    }

    //右旋
    private void rightRotate(Node rootToRight){
        Node parent = rootToRight.parent;
        Node leftToRoot = rootToRight.left;
        Node changeFather = leftToRoot.right;
        if (changeFather != null){
            changeFather.parent = rootToRight;
        }
        leftToRoot.right = rootToRight;
        leftToRoot.parent = rootToRight.parent;
        rootToRight.left = changeFather;
        rootToRight.parent = leftToRoot;
        if (parent == null){
            root = leftToRoot;
        }else if (parent.left == rootToRight){
            parent.left = leftToRoot;
        } else {
            parent.right = leftToRoot;
        }
    }

    //左旋
    private void leftRotate(Node rootToLeft){
        Node parent = rootToLeft.parent;
        Node rightToRoot = rootToLeft.right;
        Node changeFather = rightToRoot.left;
        if (changeFather != null){
            changeFather.parent = rootToLeft;
        }
        rightToRoot.left = rootToLeft;
        rightToRoot.parent = rootToLeft.parent;
        rootToLeft.right = changeFather;
        rootToLeft.parent = rightToRoot;
        if (parent == null){
            root = rightToRoot;
        }else if (parent.left == rootToLeft){
            parent.left = rightToRoot;
        } else {
            parent.right = rightToRoot;
        }
    }

    //更新
    //更新或者插入就是找空位
    private void put(int key,Object value){
        Node p = root;
        Node parent = null;
        //更新
        while (p != null){
            parent = p;
            if (key < p.key){
                p = p.left;
            }else if (key > p.key){
                p = p.right;
            }else{
                p.value = value;
                return;
            }
        }
        //新增
        Node newNode = new Node(key,value);
        if (parent == null){
            root = newNode;
        }else if (key < parent.key){
            parent.left = newNode;
            newNode.parent = parent;
        }else{
            parent.right = newNode;
            newNode.parent = parent;
        }
        fixRedRed(newNode);
    }
    //调整相邻节点为红色的情况
    void fixRedRed(Node x){
        //第一种情况：当插入节点为根节点时
        //只需要把根节点变成黑色
        if (x == root){
            x.color = Color.BLACK;
            return;
        }
        //第二种情况：插入节点的父节点为黑色
        //不需要做任何的处理
        if (isBlack(x.parent)){
            return;
        }
        //第三种情况：插入节点的父亲为红色，并且父亲的兄弟节点也是红色
        //将父亲和叔叔变黑色，祖父递归调整
        Node parent = x.parent;
        Node uncle = x.uncle();
        Node grandparent = parent.parent;
        if (isRed(uncle) && uncle != null){
            parent.color = Color.BLACK;
            uncle.color = Color.BLACK;
            grandparent.color = Color.RED;
            fixRedRed(grandparent);
            return;
        }
        //第四种情况：插入节点的父亲为红色，父节点的兄弟节点是黑色
        //如果父亲是左孩子，插入节点也是左孩子，触发LL不平衡
        if(parent.isLeftChild() && x.isLeftChild()){
            //变色
            parent.color = Color.BLACK;
            grandparent.color = Color.RED;
            //右旋
            rightRotate(grandparent);
        }
        //如果父亲是左孩子，插入节点是右孩子，触发LR不平衡
        if (parent.isLeftChild() && x.isRightChild()){
            //左旋
            leftRotate(parent);
            //变色
            x.color = Color.BLACK;
            grandparent.color = Color.RED;
            //右旋
            rightRotate(grandparent);
        }
        //如果父亲是右孩子，插入节点也是右孩子，触发RR不平衡
        if (parent.isRightChild() && x.isRightChild()){
            //变色
            parent.color = Color.BLACK;
            grandparent.color = Color.RED;
            //旋转
            leftRotate(grandparent);
        }
        //如果父亲是右孩子，插入节点是左孩子，触发RL不平衡
        if (parent.isRightChild() && x.isLeftChild()){
            //右旋
            rightRotate(parent);
            //变色
            x.color = Color.BLACK;
            grandparent.color = Color.RED;
            //左旋
            leftRotate(grandparent);
        }

    }

    //删除
    public void remove(int key){
        Node deleted = find(key);
        if (deleted == null){
            return;
        }
        doRemove(deleted);
    }
    //对删除之后的树进行调整
    private void fixDoubleBlack(Node x) {
        if (x == root){
            return;
        }
        Node parent = x.parent;
        Node brother = x.brother();
        //删除节点的兄弟是红色
        if (isRed(brother) && brother != null){
            if (x.isLeftChild()){
                leftRotate(parent);
            }else{
                rightRotate(parent);
            }
            parent.color = Color.RED;
            brother.color = Color.BLACK;
            fixDoubleBlack(x);
            return;
        }
        //删除节点的兄弟节点是黑色的，并且兄弟的孩子也都是黑色的
        if (brother != null){
            if (isBlack(brother.left) && isBlack(brother.right)){
                brother.color = Color.RED;
                if (isRed(parent)){
                    parent.color = Color.BLACK;
                }else{
                    fixDoubleBlack(parent);
                }
            }else{//删除节点的兄弟是黑色的，兄弟的孩子中存在红色
                //如果是这种情况分为以下四种情况
                //1，兄弟是父亲的左孩子，兄弟的左孩子是红色的，触发LL不平衡
                if (brother.isLeftChild() && isRed(brother.left)){
                    //旋转
                    rightRotate(parent);
                    //变色
                    brother.left.color = Color.BLACK;
                    brother.color = parent.color;
                    parent.color = Color.BLACK;
                }
                //2，兄弟是父亲的左孩子，兄弟的右孩子是红色的，触发LR不平衡
                if (brother.isLeftChild() && isRed(brother.right)){
                    //由于旋转后，brother.right为空所以先变色
                    brother.right.color = parent.color;
                    leftRotate(brother);
                    rightRotate(parent);
                    parent.color = Color.BLACK;

                }
                //3，兄弟是父亲的右孩子，兄弟的左孩子是红色的，触发RR不平衡
                if (brother.isRightChild() && isRed(brother.left)){
                    //旋转
                    leftRotate(parent);
                    //变色
                    brother.right.color = Color.BLACK;
                    brother.color = parent.color;
                    parent.color = Color.BLACK;
                }
                //4，兄弟是父亲的右孩子，兄弟的右孩子是红色的，触发RL不平衡
                if (brother.isRightChild() && isRed(brother.right)){
                    brother.left.color = parent.color;
                    rightRotate(brother);
                    leftRotate(brother);
                    parent.color = Color.BLACK;
                }
            }
        }else{
            fixDoubleBlack(parent);
        }

    }
    //执行删除逻辑
    private void doRemove(Node deleted){
        Node replaced = findReplaced(deleted);
        Node parent = deleted.parent;
        //没有孩子
        if (replaced == null){
            if (deleted == root){
                root = null;
            }else{
                //调整平衡
                if (isBlack(deleted)){
                    //删除了黑色节点
                    fixDoubleBlack(deleted);//注意传参
                }else{
                    //删除了红色节点，不做处理
                }
                //删除节点
                if (deleted.isLeftChild()){
                    parent.left = null;
                }
                if (deleted.isRightChild()){
                    parent.right = null;
                }
                //方便垃圾回收
                deleted.parent = null;
            }
            return;
        }
        //有一个孩子
        if (deleted.left == null || deleted.right == null){
            if (deleted == root){
                root.key = replaced.key;
                root.value = replaced.value;
                root.left = root.right = null;
            }else{
                if (deleted.isLeftChild()){
                    parent.left = replaced;
                }
                if (deleted.isRightChild()){
                    parent.right = replaced;
                }
                replaced.parent = parent;
                //方便垃圾回收
                deleted.left = deleted.right = null;
                //调整平衡
                if (isBlack(deleted) && isBlack(replaced)){
                    //删的是黑，剩下的还是黑
                    fixDoubleBlack(replaced);//注意传参
                }else{
                    //删除的是黑，剩下的是红
                    replaced.color = Color.BLACK;
                }
            }
        }
        //有两个孩子，转化为有0或1个孩子的节点
        //交换后继节点和待删除节点的键
        int t = deleted.key;
        deleted.key = replaced.key;
        replaced.key = t;
        //交换后继节点和待删除节点的值
        Object v = deleted.value;
        deleted.value = replaced.value;
        replaced.value = v;
        //递归的删除，执行节点有0或1个孩子的删除方法
        doRemove(replaced);
    }
    //查找删除节点
    Node find(int key){
        Node p = root;
        while (p != null){
            if (key < p.key){
                p = p.left;
            }else if (key > p.key){
                p = p.right;
            }else{
                return p;
            }
        }
        return null;
    }
    //查找剩余节点
    Node findReplaced(Node deleted){
        if (deleted.left == null && deleted.right == null){
            return null;
        }
        if (deleted.left == null && deleted.right != null){
            return deleted.right;
        }
        if (deleted.left != null && deleted.right == null){
            return deleted.left;
        }
        Node s = deleted.right;
        while (s.left != null){
            s = s.left;
        }
        return s;
    }
}