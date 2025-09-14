package star.leetcode.old.cn;

import java.util.LinkedList;
import java.util.Queue;

class FlattenBinaryTreeToLinkedList{
    //2025-05-26 16:28:08
    //二叉树展开为链表
    //编号：[114]
    
    public static void main(String[] args) {
        Solution solution = new FlattenBinaryTreeToLinkedList().new Solution();
        // TO TEST
        TreeNode tr = TreeNode.createFromArray(new int[] {1,2,5,3,4,Integer.MIN_VALUE,6});
        solution.flatten(tr);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 */

static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
    public static TreeNode createFromArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            // 处理左子节点
            if (arr[i] != Integer.MIN_VALUE) {
                current.left = new TreeNode(arr[i]);
                queue.offer(current.left);
            }
            i++;

            // 处理右子节点
            if (i < arr.length && arr[i] != Integer.MIN_VALUE) {
                current.right = new TreeNode(arr[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    // 辅助方法：层序遍历打印树结构
    public static void printLevelOrder(TreeNode root) {
        if (root == null) {
            System.out.println("Empty tree");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode current = queue.poll();
                if (current != null) {
                    System.out.print(current.val + " ");
                    queue.offer(current.left);
                    queue.offer(current.right);
                } else {
                    System.out.print("null ");
                }
            }
            System.out.println();
        }
    }
}


class Solution {
    /**
     *     1
     *   2   5
     *3    4    6
     *
     * temp = 1.right
     * 1.right = 1.left
     *
     * 2.right = 3
     * 3.right = 4
     *
     */
    public void flatten(TreeNode root) {
        if (root == null){
            return;
        }
        flatten(root.left);
        flatten(root.right);

        if (root.left != null){
            TreeNode pre = null;
            TreeNode cur = root.left;
            while (cur != null){
                pre = cur;
                cur = cur.right;
            }
            pre.right = root.right;
            root.right = root.left;
            root.left = null;
        }

    }
}
//leetcode submit region end(Prohibit modification and deletion)

}