package star.leetcode.old.cn;

class MaxConsecutiveOnesIii{
    //2025-05-22 21:22:10
    //最大连续1的个数 III
    //编号：[1004]
    
    public static void main(String[] args) {
        Solution solution = new MaxConsecutiveOnesIii().new Solution();
        // TO TEST
        System.out.println(solution.longestOnes(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1}, 3));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        public int longestOnes(int[] nums, int k) {
            // 判断窗口内 0 的个数，被迫移动左指针
            int zeroCount = 0;
            int left = 0;
            int res = 0;

            for(int right = 0; right < nums.length; right++) {
                if(nums[right] == 0){
                    zeroCount++;
                }
                while (zeroCount > k) {
                    if (nums[left] == 0){
                        zeroCount--;
                    }
                    left++;
                }

                res = Math.max(right - left + 1, res);
            }
            return res;
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}