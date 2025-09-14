package star.leetcode.old.cn;

import java.util.Arrays;

class ConstructBinaryTreeFromPreorderAndInorderTraversal{
    //2025-05-26 16:10:06
    //从前序与中序遍历序列构造二叉树
    //编号：[105]
    
    public static void main(String[] args) {
        Solution solution = new ConstructBinaryTreeFromPreorderAndInorderTraversal().new Solution();
        // TO TEST
        // 输入: preorder = [3,9,20,15,7],
        // inorder = [9,3,15,20,7]
        // 输出: [3,9,20,null,null,15,7]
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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return buildTreeCore(preorder, inorder, 0, preorder.length-1, 0, inorder.length-1);
    }

    public TreeNode buildTreeCore(int[] preorder, int[] inorder, int preIndexBegin, int preIndexEnd, int inorderBegin, int inorderEnd){
        if (preIndexBegin > preIndexEnd){
            return null;
        }
        int value = preorder[preIndexBegin];
        TreeNode root = new TreeNode(value);
        int index = find(inorder, value);
        // 1 - 0
        int leftLen = index - inorderBegin;
        root.left = buildTreeCore(preorder, inorder, preIndexBegin + 1, preIndexBegin + leftLen, inorderBegin, index - 1);
        root.right = buildTreeCore(preorder, inorder, preIndexBegin + leftLen + 1, preIndexEnd, index + 1, inorderEnd);
        return root;
    }

    private int find(int[] nums, int target){
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target){
                return i;
            }
        }
        return -1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}