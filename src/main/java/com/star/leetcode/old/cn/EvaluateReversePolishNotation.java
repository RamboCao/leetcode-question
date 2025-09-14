package star.leetcode.old.cn;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

class EvaluateReversePolishNotation{
    //2025-05-30 17:03:45
    //逆波兰表达式求值
    //编号：[150]
    
    public static void main(String[] args) {
        Solution solution = new EvaluateReversePolishNotation().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int evalRPN(String[] tokens) {
        Set<String> op = new HashSet<>();
        op.addAll(List.of("+", "-", "*", "/"));

        Stack<Integer> stack = new Stack<>();
        for (String str : tokens){
            if (!op.contains(str)){
                stack.push(Integer.valueOf(str));
            }else {
                int num1 = stack.pop();
                int num2 = stack.pop();
                if ("+".equals(str)){
                    stack.push(num1+num2);
                }else if ("-".equals(str)){
                    stack.push(num2-num1);
                } else if ("*".equals(str)) {
                    stack.push(num1 * num2);
                }else {
                    stack.push(num2/num1);
                }
            }
        }
        return stack.pop();
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}