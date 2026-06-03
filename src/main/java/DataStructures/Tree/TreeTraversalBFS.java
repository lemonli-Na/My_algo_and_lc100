package DataStructures.Tree;

import DataStructures.Queue.SeqQueue;

public class TreeTraversalBFS {
    //广度优先遍历
    static void levelOrder(BinaryTree node) {
        if (node == null) {
            return;
        }
        //创建一个队列
        SeqQueue<BinaryTree> queue = new SeqQueue<>();
        //将根节点入队列
        queue.offer(node);
        //当队列不为空时，循环执行以下操作
        while (!queue.isEmpty()) {
            //出队列一个元素
            BinaryTree temp = queue.poll();
            //访问该元素
            System.out.println(temp.value);
            //如果该元素有左子树，将左子树入队列
            if (temp.left != null) {
                queue.offer(temp.left);
            }
            //如果该元素有右子树，将右子树入队列
            if (temp.right != null) {
                queue.offer(temp.right);
            }
        }
    }
}
