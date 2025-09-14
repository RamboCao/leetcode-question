package star.leetcode.old.cn;

import java.util.HashSet;
import java.util.List;

class WordBreak{
    //2025-05-28 21:50:04
    //单词拆分
    //编号：[139]
    
    public static void main(String[] args) {
        Solution solution = new WordBreak().new Solution();
        // TO TEST
        String s = "leetcode";
        List<String> wordDict = List.of("leet", "code");

        solution.wordBreak(s, wordDict);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        HashSet<String> cache = new HashSet<>(wordDict);
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                String temp = s.substring(j, i);
                if (cache.contains(temp) && dp[j]){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}