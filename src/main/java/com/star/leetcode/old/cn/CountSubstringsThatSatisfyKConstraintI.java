package star.leetcode.old.cn;

class CountSubstringsThatSatisfyKConstraintI{
    //2025-06-09 14:28:56
    //统计满足 K 约束的子字符串数量 I
    //编号：[3258]
    
    public static void main(String[] args) {
        Solution solution = new CountSubstringsThatSatisfyKConstraintI().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        char[] arr = s.toCharArray();
        int cnt0 = 0;
        int cnt1 = 0;
        int ans = 0;
        int left = 0;
        for (int i = 0; i < s.length(); i++) {
            if (arr[i] == '1'){
                cnt1++;
            }else {
                cnt0++;
            }
            while (cnt1 > k && cnt0 > k){
                char out = arr[left];
                if (out == '0') {
                    cnt0--;
                }else {
                    cnt1--;
                }
                left++;
            }
            ans += i - left + 1;
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}