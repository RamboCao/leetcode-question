package star.leetcode.old.cn;

class CountSubarraysWhereMaxElementAppearsAtLeastKTimes{
    //2025-06-09 10:23:31
    //统计最大元素出现至少 K 次的子数组
    //编号：[2962]
    
    public static void main(String[] args) {
        Solution solution = new CountSubarraysWhereMaxElementAppearsAtLeastKTimes().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long countSubarrays(int[] nums, int k) {
        int max = 0;
        int n = nums.length;
        int count = 0;
        int left = 0;
        long ans = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        for (int right = 0; right < n; right++) {
            if (nums[right] == max){
                count++;
            }
            while (count >= k){
                ans += n - right;
                int out = nums[left];
                if (out == max){
                    count--;
                }
                left++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}