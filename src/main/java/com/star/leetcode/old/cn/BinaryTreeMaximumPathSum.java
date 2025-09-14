package star.leetcode.old.cn;

class BinaryTreeMaximumPathSum{
    //2025-07-04 21:00:43
    //二叉树中的最大路径和
    //编号：[124]
    
    public static void main(String[] args) {
        Solution solution = new BinaryTreeMaximumPathSum().new Solution();
        // TO TEST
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
    private int ans = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return ans;
    }

    public int dfs(TreeNode root){
        if (root == null){
            return 0;
        }

        int left = dfs(root.left);
        int right = dfs(root.right);
        ans = Math.max(ans, left + right + root.val);
        return Math.max(Math.max(left, right)  + root.val, 0);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}