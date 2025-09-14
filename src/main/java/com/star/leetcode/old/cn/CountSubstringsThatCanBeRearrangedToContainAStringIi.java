package star.leetcode.old.cn;

class CountSubstringsThatCanBeRearrangedToContainAStringIi{
    //2025-06-09 13:54:54
    //统计重新排列后包含另一个字符串的子字符串数目 II
    //编号：[3298]
    
    public static void main(String[] args) {
        Solution solution = new CountSubstringsThatCanBeRearrangedToContainAStringIi().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long validSubstringCount(String word1, String word2) {
        int[] cnt1 = new int[26];
        int[] cnt2 = new int[26];
        for(char s : word2.toCharArray()){
            cnt2[s - 'a'] += 1;
        }
        int left = 0;
        long ans = 0;
        char[] word1Arr = word1.toCharArray();
        for (int right = 0; right < word1.length(); right++) {
            char in = word1Arr[right];
            cnt1[in - 'a'] += 1;
            while (check(cnt1, cnt2)){
                ans += word1Arr.length - right;
                char out = word1Arr[left];
                cnt1[out - 'a']--;
                left++;
            }
        }
        return ans;
    }

    public boolean check(int[] cnt1, int[] cnt2){
        for (int i = 0; i < 26; i++) {
            if (cnt1[i] < cnt2[i]){
                return false;
            }
        }
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}