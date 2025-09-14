package star.leetcode.old.cn;

import java.util.*;

class LongestSubstringWithoutRepeatingCharacters{
    //2025-05-22 18:10:04
    //无重复字符的最长子串
    //编号：[3]
    
    public static void main(String[] args) {
        Solution solution = new LongestSubstringWithoutRepeatingCharacters().new Solution();
        // TO TEST
        String s = "pwwkew";
        System.out.println(solution.lengthOfLongestSubstring(s));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int res = 0;
        int left = 0;
        for (int i = 0; i < s.length(); i++) {
            while (set.contains(s.charAt(i))) {
                set.remove(s.charAt(left));
                left += 1;
            }
            set.add(s.charAt(i));
            res = Math.max(res, i - left + 1);
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}