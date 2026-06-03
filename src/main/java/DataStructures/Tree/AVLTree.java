package DataStructures.Tree;

public class AVLTree {
    static class AVLNode {
        int key;
        Object value;
        AVLNode left;
        AVLNode right;
        int height = 1;

        public AVLNode(int key, Object value) {
            this.key = key;
            this.value = value;
        }

        public AVLNode(int key) {
            this.key = key;
        }

        public AVLNode(int key, Object value, AVLNode left, AVLNode right) {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    //获取树节点的高度
    private int height(AVLNode node){
        if (node == null){
            return 0;
        }else{
            return node.height;
        }
    }

    //更新树节点的高度
    //参考求二叉树的最大深度
    private void updateHeight(AVLNode node){
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    //平衡因子 = 左子树高度 - 右子树高度
    //当abs(bf) <= 1时表示当前树的平衡的
    private int bf(AVLNode node){
        return height(node.left) - height(node.right);
    }

    //右旋转
    private AVLNode rightRotate(AVLNode rootToRight){
        //旋转操作
        AVLNode leftToRoot = rootToRight.left;
        AVLNode changeFather = leftToRoot.right;
        leftToRoot.right = rootToRight;
        rootToRight.left = changeFather;
        //更新高度
        updateHeight(rootToRight);
        updateHeight(leftToRoot);
        return leftToRoot;
    }

    //左旋转
    private AVLNode leftRotate(AVLNode rootToLeft){
        //旋转操作
        AVLNode rightToRoot = rootToLeft.right;
        AVLNode changeFather = rightToRoot.left;
        rightToRoot.left = rootToLeft;
        rootToLeft.right = changeFather;
        //更新高度
        updateHeight(rootToLeft);
        updateHeight(rightToRoot);
        return rightToRoot;
    }

    //先左旋左子树，再右旋根节点
    private AVLNode leftRightRotate(AVLNode node){
        //先对失衡节点左旋
        node.left = leftRotate(node.left);
        //再对根节点右旋
        return rightRotate(node);
    }

    //先右旋右子树，再左旋根节点
    private AVLNode rightLeftRotate(AVLNode node){
        //先对失衡节点右旋
        node.right = rightRotate(node.right);
        //再对根节点左旋
        return leftRotate(node);
    }

    //检查结点是否失衡
    private AVLNode balance(AVLNode node){
        if (node == null){return null;}
        if (bf(node) > 1 && bf(node.left) > 0) {//LL
            return rightRotate(node);
        } else if (bf(node) > 1 && bf(node.left) < 0) {//LR
            return leftRightRotate(node);
        } else if (bf(node) < -1 && bf(node.right) > 0) {//RR
            return rightLeftRotate(node);
        } else if (bf(node) < -1 && bf(node.right) < 0) {//RL
            return rightRotate(node);
        } else {
            return node;
        }
    }

    //插入部分
    AVLNode root;
    public void put(int key, Object value){
        root = doPut(root, key, value);
    }
    //插入的递归实现
    private AVLNode doPut(AVLNode node, int key, Object value){
        //当前节点为空
        if (node == null){
            return new AVLNode(key, value);
        }
        //当前节点是key的情况
        if (key == node.key){
            node.value = value;
            return node;
        }
        //查找子树中key是否存在
        if (key < node.key){
            node.left = doPut(node.left, key, value);//递归的向左查找
        } else {
            node.right = doPut(node.right, key, value);//递归的向右查找
        }
        //更新高度与平衡
        updateHeight(node);
        return balance(node);
    }

    //删除部分
    public void remove(int key){
        root = doRemove(root, key);
    }
    private AVLNode doRemove(AVLNode node, int key){
        if (node == null){
            return null;
        }
        if (key < node.key){
            node.left = doRemove(node.left, key);
        } else if (key > node.key) {
            node.right = doRemove(node.right, key);
        } else {
            if (node.left == null && node.right == null){ //没有孩子
                return null;
            } else if (node.left == null) { //只有右孩子
                node = node.right;
            } else if (node.right == null) { //只有左孩子
                node = node.left;
            } else { //有俩孩子
                //寻找当前节点的后继节点,在右子树的左子树中一直找到头
                AVLNode successor = node.right;
                while (successor.left != null){
                    successor = successor.left;
                }
                //处理后继节点的右子树
                //让后继节点的右孩子上位到后继节点的位置
                successor.right = doRemove(node.right, successor.key);
                successor.left = node.left;
                //使用后继节点代替删除节点
                node = successor;
            }
        }
        //更新高度和平衡
        updateHeight(node);
        return balance(node);
    }
}
