package star.leetcode.old.cn;

import java.util.Arrays;

class SuccessfulPairsOfSpellsAndPotions {
    //2025-06-10 16:25:29
    //咒语和药水的成功对数
    //编号：[2300]

    public static void main(String[] args) {
        Solution solution = new SuccessfulPairsOfSpellsAndPotions().new Solution();
        // TO TEST
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] successfulPairs(int[] spells, int[] potions, long success) {
            int[] ans = new int[spells.length];
            int i = 0;
            Arrays.sort(potions);
            for (int spell : spells) {
                int left = -1;
                int right = potions.length;
                while (left + 1 < right) {
                    int mid = (right - left) / 2 + left;
                    if (potions[mid] > (success - 1) / spell) {
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                ans[i] = potions.length - right;
                i++;
            }
            return ans;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}