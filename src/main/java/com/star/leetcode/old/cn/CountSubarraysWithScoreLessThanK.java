package star.leetcode.old.cn;

class CountSubarraysWithScoreLessThanK{
    //2025-06-09 14:38:01
    //统计得分小于 K 的子数组数目
    //编号：[2302]
    
    public static void main(String[] args) {
        Solution solution = new CountSubarraysWithScoreLessThanK().new Solution();
        // TO TEST
        solution.countSubarrays(new int[]{1, 2, 3, 4, 5}, 10);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long countSubarrays(int[] nums, long k) {
        long ans = 0;
        int len = nums.length;
        int left = 0;
        long score = 0;
        long sum = 0;
        for (int right = 0; right < len; right++) {
            sum += nums[right];
            score = sum * (right - left + 1);
            while (score >= k){
                sum -= nums[left];
                left++;
                score = sum * (right - left + 1);
            }
            ans += right - left + 1;
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}