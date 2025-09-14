package star.leetcode.old.cn;

import java.util.Stack;

class LongestValidParentheses{
    //2025-06-30 21:08:08
    //最长有效括号
    //编号：[32]
    
    public static void main(String[] args) {
        Solution solution = new LongestValidParentheses().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        char[] chars = s.toCharArray();
        stack.push(-1);
        int ans = 0;
        for (int i = 0; i < chars.length; i++){
            if (chars[i] == '('){
                stack.push(i);
            }else {
                stack.pop();
                if (!stack.isEmpty()){
                    ans = Math.max(ans, i - stack.peek());
                }else {
                    stack.push(i);
                }
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}