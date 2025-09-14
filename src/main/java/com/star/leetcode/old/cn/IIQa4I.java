package star.leetcode.old.cn;

import java.util.Stack;

class IIQa4I{
    //2025-06-12 13:38:07
    //每日温度
    //编号：[LCR 038]
    
    public static void main(String[] args) {
        Solution solution = new IIQa4I().new Solution();
        // TO TEST
        solution.dailyTemperatures(new int[]{73,74,75,71,69,72,76,73});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // [73,74,75,71,69,72,76,73]
        // [1,1,4,2,1,1,0,0]
        Stack<Integer> stack = new Stack<>();
        int[] ans = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]){
                int index = stack.pop();
                ans[index] = i-index;
            }
            stack.push(i);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}