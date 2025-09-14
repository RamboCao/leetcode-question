package star.leetcode.old.cn;

class ShortestAndLexicographicallySmallestBeautifulString{
    //2025-06-08 20:34:00
    //最短且字典序最小的美丽子字符串
    //编号：[2904]
    
    public static void main(String[] args) {
        Solution solution = new ShortestAndLexicographicallySmallestBeautifulString().new Solution();
        // TO TEST
        solution.shortestBeautifulSubstring("100011001", 3);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int len = s.length();
        int count = 0;
        char[] chars = s.toCharArray();
        int left = 0;
        if (s.replace("0", "").length() < k){
            return "";
        }
        String ans = s;
        for (int right = 0; right < len; right++) {
            if (chars[right] == '1'){
                count++;
            }
            while(count > k || chars[left] == '0'){
                char out = chars[left];
                if (out == '1'){
                    count--;
                }
                left += 1;
            }
            if (count == k){
                String temp = s.substring(left, right + 1);
                if (temp.length() < ans.length() || temp.length() == ans.length() && temp.compareTo(ans) < 0 ){
                    ans = temp;
                }
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}