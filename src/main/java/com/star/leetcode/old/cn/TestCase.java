package star.leetcode.old.cn;

public class TestCase {

    public int rob(int[] nums) {
        return Math.max(robCore(nums, 2, nums.length-2) + nums[0], robCore(nums, 1, nums.length-1));
    }

    // 左闭右闭
    private int robCore(int[] nums, int left, int right){
        int[] dp = new int[right - left + 1];
        dp[0] = nums[left];
        dp[1] = Math.max(nums[left], nums[left+1]);
        for (int i = left+2; i <= right; i++) {
            dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i]);
        }
        return dp[right];
    }

    public static void main(String[] args) {


    }
}
