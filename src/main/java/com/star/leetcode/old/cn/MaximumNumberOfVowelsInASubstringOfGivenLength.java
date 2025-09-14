package star.leetcode.old.cn;

import java.util.HashSet;
import java.util.List;

class MaximumNumberOfVowelsInASubstringOfGivenLength {
    //2025-06-05 17:05:09
    //定长子串中元音的最大数目
    //编号：[1456]

    public static void main(String[] args) {
        Solution solution = new MaximumNumberOfVowelsInASubstringOfGivenLength().new Solution();
        // TO TEST
        System.out.println(solution.maxVowels("weallloveyou", 7));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int maxVowels(String s, int k) {
            int len = s.length();
            int count = 0;
            int maxCount = 0;
            char[] words = s.toCharArray();
            for (int i = 0; i < len; i++){
                // 进入窗口
                if (words[i] == 'a' || words[i] == 'e' || words[i] == 'i' || words[i] == 'o' || words[i] == 'u'){
                    count++;
                }
                // == k-1 时就需要跳出来计算 maxCount 了
                // 窗口长度不满足
                if (i < k-1){
                    continue;
                }
                maxCount = Math.max(count, maxCount);
                // 划出窗口
                char c = words[i-k+1];
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    count--;
                }
            }
            return maxCount;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}