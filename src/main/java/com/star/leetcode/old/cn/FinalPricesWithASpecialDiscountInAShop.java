package star.leetcode.old.cn;

import java.util.Stack;

class FinalPricesWithASpecialDiscountInAShop{
    //2025-06-12 16:23:41
    //商品折扣后的最终价格
    //编号：[1475]
    
    public static void main(String[] args) {
        Solution solution = new FinalPricesWithASpecialDiscountInAShop().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] finalPrices(int[] prices) {
        // 右边小于等于当前数的第一个数字
        // [8, 4, 6, 2, 3]
        // 8  4
        //
        int n = prices.length;
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && prices[i] <= prices[stack.peek()]){
                int index = stack.pop();
                prices[index] = prices[index] - prices[i];
            }
            stack.push(i);
        }
        return prices;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}