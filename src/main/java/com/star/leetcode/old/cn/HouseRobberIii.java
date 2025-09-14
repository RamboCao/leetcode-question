package star.leetcode.old.cn;

class HouseRobberIii{
    //2025-05-31 21:37:37
    //打家劫舍 III
    //编号：[337]
    
    public static void main(String[] args) {
        Solution solution = new HouseRobberIii().new Solution();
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
    public int rob(TreeNode root) {
        int[] result = robCore(root);
        return Math.max(result[0], result[1]);
    }

    public int[] robCore(TreeNode node){
        if (node == null){
            return new int[]{0,0};
        }
        // left[] left[0] 选, left[1] 不选
        int[] left = robCore(node.left);
        int[] right = robCore(node.right);

        // 选 node 节点
        int select = left[1] + right[1] + node.val;
        int notSelect = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[]{select, notSelect};
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}