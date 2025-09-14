package star.leetcode.old.cn;

class PalindromeNumber{
    //2025-05-24 15:07:30
    //回文数
    //编号：[9]
    
    public static void main(String[] args) {
        Solution solution = new PalindromeNumber().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0){
            return false;
        }
        int reverse = reverse(x);
        return  x == reverse;
    }

    public int reverse(int x){
        int res = 0;
        while (x > 0){
            if (x >= 10){
                res = res * 10 + x % 10;
            }else {
                res = res * 10 + x;
            }
            x /= 10;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}