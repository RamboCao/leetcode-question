//package star.leetcode.old.cn;
//
//import java.util.ArrayList;
//import java.util.List;
//
//class SerializeAndDeserializeBinaryTree{
//    //2025-06-03 21:39:08
//    //二叉树的序列化与反序列化
//    //编号：[297]
//
//    public static void main(String[] args) {
//        Solution solution = new SerializeAndDeserializeBinaryTree().new Solution();
//        // TO TEST
//    }
//
//    //leetcode submit region begin(Prohibit modification and deletion)
///**
// * Definition for a binary tree node.
// * public class TreeNode {
// *     int val;
// *     TreeNode left;
// *     TreeNode right;
// *     TreeNode(int x) { val = x; }
// * }
// */
//public class Codec {
//
//    private final List<String> res = new ArrayList<>();
//    // Encodes a tree to a single string.
//    public String serialize(TreeNode root) {
//        inorder(root);
//        return res.toString();
//    }
//
//    private void inorder(TreeNode root){
//        if (root != null){
//            res.add(null);
//            inorder(root.left);
//            inorder(root.right);
//        }
//        res.add(null);
//    }
//
//    // Decodes your encoded data to tree.
//    public TreeNode deserialize(String data) {
//
//    }
//}
//
//// Your Codec object will be instantiated and called as such:
//// Codec ser = new Codec();
//// Codec deser = new Codec();
//// TreeNode ans = deser.deserialize(ser.serialize(root));
////leetcode submit region end(Prohibit modification and deletion)
//
//}