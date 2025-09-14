package star.leetcode.old.cn;

class NumberOfSubstringsContainingAllThreeCharacters{
    //2025-06-09 10:01:58
    //包含所有三种字符的子字符串数目
    //编号：[1358]
    
    public static void main(String[] args) {
        Solution solution = new NumberOfSubstringsContainingAllThreeCharacters().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numberOfSubstrings(String s) {
        int len = s.length();
        int left = 0;
        int[] count = new int[3];
        int ans = 0;
        char[] array = s.toCharArray();
        for (int right = 0; right < len; right++) {
            count[array[right] - 'a']++;
            while (count[0] >= 1 && count[1] >= 1 && count[2] >= 1){
                // left - right 满足, 那么 left - len -1 都满足
                ans += len - right;
                // 4 +
                char out = array[left];
                count[out - 'a']--;
                left++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}