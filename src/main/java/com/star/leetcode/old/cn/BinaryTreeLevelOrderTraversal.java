package star.leetcode.old.cn;

import java.util.*;

class BinaryTreeLevelOrderTraversal{
    //2025-07-02 16:05:27
    //二叉树的层序遍历
    //编号：[102]
    
    public static void main(String[] args) {
        Solution solution = new BinaryTreeLevelOrderTraversal().new Solution();
        // TO TEST
        //  输入：root = [3,9,20,null,null,15,7]
        //  输出：[[3],[9,20],[15,7]]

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

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        dfs(0, root, ans);
        return ans;
    }

    public void dfs(int i, TreeNode root, List<List<Integer>> ans){
        if (root == null){
            return;
        }
        if (ans.size() > i){
            ans.get(i).add(root.val);
        }else {
            List<Integer> temp = new ArrayList<>();
            temp.add(root.val);
            ans.add(temp);
        }

        dfs(i+1, root.left, ans);
        dfs(i+1, root.right, ans);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}