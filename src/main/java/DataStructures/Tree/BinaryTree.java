package DataStructures.Tree;


public class BinaryTree {
    public int value;//数据域
    public BinaryTree left;//左子树指针
    public BinaryTree right;//右子树指针

    public BinaryTree(int value){
        this.value = value;
    }

    public BinaryTree(BinaryTree left, int value, BinaryTree right){
        this.left = left;
        this.value = value;
        this.right = right;
    }
}
