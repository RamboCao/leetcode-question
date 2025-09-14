package star.leetcode.old.cn;

import java.lang.reflect.Array;
import java.util.Arrays;

class CompareStringsByFrequencyOfTheSmallestCharacter{
    //2025-06-11 10:37:08
    //比较字符串最小字母出现频次
    //编号：[1170]
    
    public static void main(String[] args) {
        Solution solution = new CompareStringsByFrequencyOfTheSmallestCharacter().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        // 输入：queries = ["cbd"], words = ["zaaaz"]
        // dcce f(s) = 2 c 最小, 出现两次
        int[] wordsCnt = new int[words.length];
        for (int i = 0; i < words.length; i++){
            wordsCnt[i] = f(words[i]);
        }
        int[] queriesCnt = new int[queries.length];
        for (int i = 0; i < queries.length; i++){
            queriesCnt[i] = f(queries[i]);
        }

        Arrays.sort(wordsCnt);
        int[] ans = new int[queries.length];
        for (int i = 0; i < queriesCnt.length; i++){
            ans[i] = words.length - lowBound(wordsCnt, queriesCnt[i] + 1);
        }
        return ans;

    }

    @SuppressWarnings("all")
    private int lowBound(int[] nums, int target){
        int left = -1;
        int right = nums.length;
        while (left + 1 < right){
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }

    public int f(String s){
        char[] arr = s.toCharArray();
        int[] count = new int[26];
        for (char ch : arr){
            count[ch - 'a'] ++;
        }
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0){
                return count[i];
            }
        }
        return 0;
     }
}
//leetcode submit region end(Prohibit modification and deletion)

}