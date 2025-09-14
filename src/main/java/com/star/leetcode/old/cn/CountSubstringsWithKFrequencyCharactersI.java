package star.leetcode.old.cn;

class CountSubstringsWithKFrequencyCharactersI{
    //2025-06-09 10:34:10
    //字符至少出现 K 次的子字符串 I
    //编号：[3325]
    
    public static void main(String[] args) {
        Solution solution = new CountSubstringsWithKFrequencyCharactersI().new Solution();
        // TO TEST
        solution.numberOfSubstrings("abacb", 2);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numberOfSubstrings(String s, int k) {
        char[] arr = s.toCharArray();
        int n = s.length();
        int left = 0;
        int[] count = new int[26];
        int ans = 0;
        for (int right = 0; right < n; right++) {
            count[arr[right]-'a']++;
            while (count[arr[right] - 'a'] >= k){
                ans += n - right;
                char out = arr[left];
                count[out - 'a']--;
                left++;
            }
        }
        return ans;
    }

    private boolean max(int[] count, int k){
        for (int i = 0; i < 26; i++){
            if (count[i] >= k){
                return true;
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}