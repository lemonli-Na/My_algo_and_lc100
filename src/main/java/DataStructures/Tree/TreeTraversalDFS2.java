package DataStructures.Tree;


import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//非递归实现
public class TreeTraversalDFS2 {

    //前序遍历 根-》左-》右
    public List<Integer> preOrder(BinaryTree root){
        //我们使用一个占记住来时路，方便我们回溯
        Stack<BinaryTree> preStk = new Stack<>();
        //结果列表
        List<Integer> res = new ArrayList<>();
        //表示当前节点
        BinaryTree curr = root;
        while (!preStk.isEmpty() || curr != null){
            if (curr != null){
                //记录来时路
                preStk.push(curr);
                //访问当前节点
                res.add(curr.value);
                //访问左节点
                curr = curr.left;
            }else{
                BinaryTree pop = preStk.pop();
                curr = pop.right;
            }
        }
        return res;
    }

    //中序遍历 左-》根-》右
    public List<Integer> inOrder(BinaryTree root){
        Stack<BinaryTree> inStk = new Stack<>();
        List<Integer> res = new ArrayList<>();
        BinaryTree curr = root;
        while (!inStk.isEmpty() || curr != null){
            //中序遍历可以一直访问左孩子直到没有左孩子
            while (curr != null){
                inStk.push(curr);
                curr = curr.left;
            }
            curr = inStk.pop();
            res.add(curr.value);
            curr = curr.right;
        }
        return res;
    }

    //后序遍历 左-》右-》根
    public List<Integer> postorderTraversal(BinaryTree root) {
        List<Integer> result = new ArrayList<>();
        Stack<BinaryTree> stack = new Stack<>();
        BinaryTree lastVisited = null;

        while (root != null || !stack.isEmpty()) {
            // 一直向左走
            while (root != null) {
                stack.push(root);
                root = root.left;
            }

            BinaryTree peek = stack.peek();

            // 如果右子树不存在，或右子树已访问过，则访问当前节点
            if (peek.right == null || peek.right == lastVisited) {
                result.add(peek.value);
                stack.pop();
                lastVisited = peek;
            } else {
                // 否则处理右子树
                root = peek.right;
            }
        }

        return result;
    }
}
