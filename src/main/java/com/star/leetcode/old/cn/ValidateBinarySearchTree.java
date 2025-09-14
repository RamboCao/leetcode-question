package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class ValidateBinarySearchTree{
    //2025-05-28 17:32:42
    //验证二叉搜索树
    //编号：[98]
    
    public static void main(String[] args) {
        Solution solution = new ValidateBinarySearchTree().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 *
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
    public boolean isValidBST(TreeNode root) {
        return isValidBSTCore(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValidBSTCore(TreeNode root, long leftMin, long rightMax){
        if (root == null){
            return true;
        }
        long val = root.val;
        return val > leftMin && val < rightMax && isValidBSTCore(root.left, leftMin, val) && isValidBSTCore(root.right, val, rightMax);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}