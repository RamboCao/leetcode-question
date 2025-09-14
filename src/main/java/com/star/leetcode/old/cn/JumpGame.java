package star.leetcode.old.cn;

class JumpGame{
    //2025-05-25 15:39:01
    //跳跃游戏
    //编号：[55]
    
    public static void main(String[] args) {
        Solution solution = new JumpGame().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean canJump(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (max >= i){
                max = Math.max(max, i + nums[i]);
            }
        }
        return max >= nums.length - 1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}