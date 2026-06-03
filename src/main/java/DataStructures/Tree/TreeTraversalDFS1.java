package DataStructures.Tree;

/*二叉树的遍历
广度优先遍历：访问距离根节点最近的结点
深度优先遍历：对于二叉树，深度优先遍历可以分为三种（要深入到叶子结点）
1，前序遍历，对于每一颗子树，先访问该结点，然后是左子树，最后是右子树
2，中序遍历，对于每一颗子树，先访问左子树，然后是该节点，最后是右子树
3，后序遍历，对于每一颗子树，先访问左子树，然后是右子树，最后是该结点
*/

//递归实现
public class TreeTraversalDFS1 {
    //前序遍历
    static void preOrder(BinaryTree node) {
        if (node == null) {
            return;
        }
        //首先访问结点的值
        System.out.println(node.value);
        //访问该结点的左子树
        preOrder(node.left);
        //访问该结点的右子树
        preOrder(node.right);
    }

    //中序遍历
    static void inOrder(BinaryTree node) {
        if (node == null){
            return;
        }
        //首先访问左子树
        inOrder(node.left);
        //访问该结点的值
        System.out.println(node.value);
        //访问右子树
        inOrder(node.right);
    }

    //后序遍历
    static void postOrder(BinaryTree node) {
        if (node == null){
            return;
        }
        //首先访问左子树
        postOrder(node.left);
        //再访问该结点的值
        System.out.println(node.value);
        //访问右子树
        postOrder(node.right);
    }
}
