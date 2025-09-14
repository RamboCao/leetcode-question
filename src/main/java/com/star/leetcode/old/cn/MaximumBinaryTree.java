package star.leetcode.old.cn;

import java.util.ArrayDeque;
import java.util.Deque;

class MaximumBinaryTree{
    //2025-06-13 22:26:14
    //最大二叉树
    //编号：[654]
    
    public static void main(String[] args) {
        Solution solution = new MaximumBinaryTree().new Solution();
        // TO TEST
        solution.constructMaximumBinaryTree(new int[]{3,2,1,6,0,5});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 */

public class TreeNode {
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
}

class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        for (int num : nums) {
            TreeNode node = new TreeNode(num);
            while (!stack.isEmpty() && node.val > stack.peekFirst().val) {
                node.left = stack.removeFirst();
            }
            if (!stack.isEmpty()) {
                stack.peekFirst().right = node;
            }
            stack.addFirst(node);

        }
        return stack.peekLast();
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}