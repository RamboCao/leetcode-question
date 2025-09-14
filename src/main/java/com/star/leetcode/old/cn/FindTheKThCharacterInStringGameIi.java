package star.leetcode.old.cn;

import java.util.Arrays;

class FindTheKThCharacterInStringGameIi{
    //2025-07-05 23:01:36
    //找出第 K 个字符 II
    //编号：[3307]
    
    public static void main(String[] args) {
        Solution solution = new FindTheKThCharacterInStringGameIi().new Solution();
        // TO TEST
        System.out.println(solution.kthCharacter(10, new int[]{0, 1, 0, 1}));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public char kthCharacter(long k, int[] operations) {
        char[] word = new char[26];
        for (int i = 0; i < 26; i++) {
            word[i] = (char) ('a' + i);
        }
        StringBuilder sb = new StringBuilder("a");
        StringBuilder ans = new StringBuilder();
        for (int x : operations){
            if (x == 0){
                ans.append(sb).append(sb);
            }else {
                for(char c : sb.toString().toCharArray()){
                    ans.append(c);
                    ans.append(word[(c+1) % 26]);
                }
            }
        }
        return 'a';
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}