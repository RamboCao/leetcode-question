package star.leetcode.old.cn;

class JumpGameIi{
    //2025-05-25 16:03:23
    //跳跃游戏 II
    //编号：[45]
    
    public static void main(String[] args) {
        Solution solution = new JumpGameIi().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int jump(int[] nums) {
        int max = 0;
        int ans = 0;
        int end = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            max = Math.max(max, i + nums[i]);
            if (i == end){
                end = max;
                ans++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}