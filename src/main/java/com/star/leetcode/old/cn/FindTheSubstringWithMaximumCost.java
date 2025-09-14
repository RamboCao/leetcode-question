package star.leetcode.old.cn;

class FindTheSubstringWithMaximumCost{
    //2025-06-17 22:17:46
    //找到最大开销的子字符串
    //编号：[2606]
    
    public static void main(String[] args) {
        Solution solution = new FindTheSubstringWithMaximumCost().new Solution();
        // TO TEST
        solution.maximumCostSubstring("abc", "abc", new int[]{-1,-1,-1});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        public int maximumCostSubstring(String s, String chars, int[] vals) {
            char[] chs = chars.toCharArray();
            int[] scores = new int[26];
            for(int i = 0; i < 26; i++){
                scores[i] = i+1;
            }
            for(int i = 0; i < chs.length; i++){
                char c = chs[i];
                scores[c - 'a'] = vals[i];
            }
            int[] sh = new int[s.length()];
            for(int i = 0; i < s.length(); i++){
                sh[i] = scores[s.charAt(i) - 'a'];
            }
            return maxSum(sh);

        }

        private int maxSum(int[] nums){
            int f = 0;
            int ans = Integer.MIN_VALUE;
            for(int x : nums){
                f = Math.max(f, 0) + x;
                ans = Math.max(f, ans);
            }
            return ans < 0 ? -1 : ans;
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}