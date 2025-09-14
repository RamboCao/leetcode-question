package star.leetcode.old.cn;

import java.util.Arrays;
import java.util.Stack;

class NextGreaterElementIi{
    //2025-06-12 16:44:08
    //下一个更大元素 II
    //编号：[503]
    
    public static void main(String[] args) {
        Solution solution = new NextGreaterElementIi().new Solution();
        // TO TEST
        solution.nextGreaterElements(new int[]{1,2,3,4,3});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < 2 * n; i++) {
            int x = nums[i%n];
            while (!stack.isEmpty() && x > nums[stack.peek()]){
                ans[stack.pop()] = x;
            }
            if (i < n){
                stack.push(i%n);
            }
        }
        return ans;
    }

    public int[] old(int[] nums){
        int n = nums.length;
        int[] newNums = new int[n * 2];
        for (int i = 0; i < 2 * n; i++) {
            newNums[i] = nums[i%n];
        }
        int[] temp = new int[2 * n];
        Arrays.fill(temp, -1);
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < 2*n; i++){
            while (!stack.isEmpty() && newNums[stack.peek()] < newNums[i]){
                int index = stack.pop();
                temp[index] = newNums[i];
            }
            stack.push(i);
        }
        int[] ans = new int[n];
        System.arraycopy(temp, 0, ans, 0, n);
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}