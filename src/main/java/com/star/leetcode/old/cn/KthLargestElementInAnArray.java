package star.leetcode.old.cn;

import java.util.Comparator;
import java.util.PriorityQueue;

class KthLargestElementInAnArray{
    //2025-06-01 21:35:12
    //数组中的第K个最大元素
    //编号：[215]
    
    public static void main(String[] args) {
        Solution solution = new KthLargestElementInAnArray().new Solution();
        // TO TEST
        solution.findKthLargest(new int[] {3,1,2,5,6,4}, 2);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
        });

        for (int num : nums) {
            queue.add(num);
            if (queue.size() > k){
                queue.poll();
            }
        }

        return !queue.isEmpty()? queue.peek() : 0;
    }


}
//leetcode submit region end(Prohibit modification and deletion)

}