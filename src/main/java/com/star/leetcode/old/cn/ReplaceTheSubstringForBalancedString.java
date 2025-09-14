package star.leetcode.old.cn;

class ReplaceTheSubstringForBalancedString{
    //2025-06-08 21:31:40
    //替换子串得到平衡字符串
    //编号：[1234]
    
    public static void main(String[] args) {
        Solution solution = new ReplaceTheSubstringForBalancedString().new Solution();
        // TO TES
        solution.balancedString("1234");
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int balancedString(String s) {
        int[] count = new int['X'];
        char[] chars = s.toCharArray();
        for (char c : chars){
            count[c] += 1;
        }
        int n = s.length();
        int m = n / 4;
        int ans = n;
        if (count['Q'] == m && count['W'] == m && count['E'] == m && count['R'] == m){
            return 0;
        }
        int left = 0;
        for (int right = 0; right < n; right++) {
            count[chars[right]]--;
            while (count['Q'] <= m && count['W'] <= m && count['E'] <= m && count['R'] <= m){
                ans = Math.min(ans, right-left+1);
                char out = chars[left];
                count[out]++;
                left++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}