package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class FindAllAnagramsInAString{
    //2025-06-24 22:27:30
    //找到字符串中所有字母异位词
    //编号：[438]
    
    public static void main(String[] args) {
        Solution solution = new FindAllAnagramsInAString().new Solution();
        // TO TEST
        solution.findAnagrams("aa", "bb");
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {

        public List<Integer> findAnagrams(String s, String p) {
            int m = s.length();
            int n = p.length();
            char[] sChar = s.toCharArray();
            int left = 0;
            int[] sCount = new int[26];
            int[] pCount = new int[26];

            for(int i = 0; i < p.length(); i++){
                pCount[p.charAt(i) - 'a'] ++;
            }

            List<Integer> ans = new ArrayList();
            for(int i = 0; i < m; i++){
                sCount[sChar[i]-'a']++;
                if (i < n-1){
                    continue;
                }
                if(compare(sCount, pCount)){
                    ans.add(i-n+1);
                }
                sCount[sChar[left]-'a']--;
                left++;
            }
            return ans;
        }

        private boolean compare(int[] sCount, int[] pCount){
            for(int i = 0; i < 26; i++){
                if(sCount[i] != pCount[i]){
                    return false;
                }
            }
            return true;
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}