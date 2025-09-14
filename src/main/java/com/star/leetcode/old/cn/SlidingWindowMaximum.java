package star.leetcode.old.cn;

import java.util.ArrayDeque;
import java.util.Deque;

class SlidingWindowMaximum{
    //2025-06-25 21:32:41
    //滑动窗口最大值
    //编号：[239]
    
    public static void main(String[] args) {
        Solution solution = new SlidingWindowMaximum().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int len = nums.length;
        Deque<Integer> deque = new ArrayDeque<>();
        int[] ans = new int[len-k+1];
        for(int i = 0; i < len; i++){
            int in = nums[i];
            while (!deque.isEmpty() && nums[deque.getLast()] <= in){
                deque.removeLast();
            }
            deque.addLast(i);

            if (!deque.isEmpty() && i - deque.getFirst() >= k){
                deque.removeFirst();
            }
            if (i >= k-1){
                ans[i-k+1] = nums[deque.getFirst()];
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}