package star.leetcode.old.cn;

class SymmetricTree{
    //2025-05-28 20:56:44
    //对称二叉树
    //编号：[101]
    
    public static void main(String[] args) {
        Solution solution = new SymmetricTree().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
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
    public boolean isSymmetric(TreeNode root) {
        if(root == null){
            return true;
        }
        return isSymmetricCore(root, root);
    }

    private boolean isSymmetricCore(TreeNode left, TreeNode right){
        if (left == null && right == null){
            return true;
        }
        if (left == null){
            return false;
        }
        if (right == null){
            return false;
        }

        return left.val == right.val && isSymmetricCore(left.left, right.right) && isSymmetricCore(left.right, right.left);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}