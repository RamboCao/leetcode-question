package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class WNC0Lk{
    //2025-07-03 09:48:51
    //二叉树的右视图
    //编号：[LCR 046]
    
    public static void main(String[] args) {
        Solution solution = new WNC0Lk().new Solution();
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
    List<Integer> ans = new ArrayList<>();
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null){
            return ans;
        }
        dfs(root, 0, ans);
        return ans;
    }

    public void dfs(TreeNode root, int i, List<Integer> ans){
        if (root == null){
            return;
        }
        if (ans.size() <= i){
            ans.add(root.val);
        }
        dfs(root.right, i+1, ans);
        dfs(root.left, i+1, ans);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}