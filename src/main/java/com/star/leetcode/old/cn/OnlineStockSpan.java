package star.leetcode.old.cn;

import java.util.Arrays;
import java.util.Stack;

class OnlineStockSpan{
    //2025-06-12 21:59:28
    //股票价格跨度
    //编号：[901]
    
    public static void main(String[] args) {
        StockSpanner solution = new OnlineStockSpan().new StockSpanner();
        // TO TEST
        solution.next(100);
        solution.next(80);
        solution.next(60);
        solution.next(70);
        solution.next(60);
        solution.next(75);
        solution.next(85);

    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class StockSpanner {

    private Stack<int[]> minStack;
    private int i = -1;

    public StockSpanner() {
        minStack = new Stack<>();
        minStack.push(new int[]{-1, Integer.MAX_VALUE});
    }
    
    public int next(int price) {
        int ans = 0;
        i++;
        while (!minStack.isEmpty() && minStack.peek()[1] <= price){
            minStack.pop();
        }
        ans = i - minStack.peek()[0];
        minStack.push(new int[]{i, price});
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
//leetcode submit region end(Prohibit modification and deletion)

}