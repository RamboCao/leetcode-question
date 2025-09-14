package star.leetcode.old.cn;

import java.util.Stack;

class DailyTemperatures{
    //2025-06-04 13:42:10
    //每日温度
    //编号：[739]
    
    public static void main(String[] args) {
        Solution solution = new DailyTemperatures().new Solution();
        // TO TEST
        // [73,74,75,71,69,72,76,73]
        // 输出: [1,1,4,2,1,1,0,0]
        // 1
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // 单调栈
        int len = temperatures.length;
        int i = 0;
        int[] result = new int[len];
        // 最大栈, 栈顶到栈底增大
        // 60  栈顶
        // 78
        // 80
        Stack<Integer> maxStack = new Stack<>();
        while (i < len) {
            while (!maxStack.isEmpty() && temperatures[maxStack.peek()] < temperatures[i]){
                int index = maxStack.peek();
                result[index] = i - index;
                maxStack.pop();
            }
            maxStack.push(i);
            i++;
        }
        return result;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}