package star.leetcode.old.cn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

class NextGreaterElementI{
    //2025-06-12 16:33:25
    //下一个更大元素 I
    //编号：[496]
    
    public static void main(String[] args) {
        Solution solution = new NextGreaterElementI().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];

        HashMap<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < nums2.length; i++) {
            while (!stack.isEmpty() && nums2[i] > stack.peek()){
                int value = stack.pop();
                map.put(value, nums2[i]);
            }
            stack.push(nums2[i]);
        }

        for (int i=0; i < nums1.length; i++){
            ans[i] = map.getOrDefault(nums1[i], -1);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}