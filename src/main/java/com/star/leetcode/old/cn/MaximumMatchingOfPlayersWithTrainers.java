package star.leetcode.old.cn;

import java.util.Arrays;

class MaximumMatchingOfPlayersWithTrainers{
    //2025-07-13 21:51:37
    //运动员和训练师的最大匹配数
    //编号：[2410]
    
    public static void main(String[] args) {
        Solution solution = new MaximumMatchingOfPlayersWithTrainers().new Solution();
        // TO TEST
        solution.matchPlayersAndTrainers(new int[] {1}, new int[]{1});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);
        int j = 0;
        int n = players.length;
        int m = trainers.length;
        for(int i = 0; i < n; i++){
            int p = players[i];
            while (j < m && p > trainers[j]) {
                j++;
            }
            if (j == m){
                return i;
            }
            j++;
        }
        return n;
    }

    private int lowBound(int[] nums, int target){
        int left = -1;
        int right = nums.length;
        while (left + 1 < right){
            int mid = (right - left) / 2 + left;
            if (nums[mid] >= target){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}