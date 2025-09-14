package star.leetcode.old.cn;

import java.util.Arrays;

class KRadiusSubarrayAverages{
    //2025-06-06 16:03:28
    //半径为 k 的子数组平均值
    //编号：[2090]
    
    public static void main(String[] args) {
        Solution solution = new KRadiusSubarrayAverages().new Solution();
        // TO TEST
        System.out.println(Arrays.toString(solution.getAverages(new int[]{7, 4, 3, 9, 1, 8, 5, 2, 6}, 3)));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] getAverages(int[] nums, int k) {
        long sum = 0;
        int len = nums.length;
        int[] result = new int[len];
        Arrays.fill(result, -1);

        for (int i = 0; i < len; i++){
            sum += nums[i];
            if (i < 2 * k){
                continue;
            }
            result[i-k] = (int) (sum / (2 * k + 1));
            sum -= nums[i-2 * k];
        }
        return result;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}