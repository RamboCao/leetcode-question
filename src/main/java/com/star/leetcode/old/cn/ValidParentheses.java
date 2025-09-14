package star.leetcode.old.cn;

import java.util.*;

class ValidParentheses{
    //2025-05-24 19:55:40
    //有效的括号
    //编号：[20]
    
    public static void main(String[] args) {
        Solution solution = new ValidParentheses().new Solution();
        // TO TEST
        solution.isValid("()");
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {


    public boolean isValid(String s) {
        Map<Character, Character> cache = new HashMap<>();
        cache.put(')', '(');
        cache.put(']', '[');
        cache.put('}', '{');


        Stack<Character> stack = new Stack<>();
        int index = 0;
        while (index < s.length()) {
            char ch = s.charAt(index);
            if (cache.containsValue(ch)) {
                stack.push(s.charAt(index));
            } else {
                if (!stack.isEmpty()){
                    if (!cache.get(ch).equals(stack.pop())) {
                        return false;
                    }
                }else {
                    return false;
                }
            }
            index++;
        }
        return stack.isEmpty();
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}