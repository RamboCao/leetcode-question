package star.leetcode.old.cn;

class ReverseInteger{
    //2025-05-24 14:59:46
    //整数反转
    //编号：[7]
    
    public static void main(String[] args) {
        Solution solution = new ReverseInteger().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int reverse(int x) {
        return (int) (x > 0 ? reverserCore(x) : -1 * reverserCore(-x));
    }

    public long reverserCore(long x){
        long res = 0;
        while (x > 0) {
            if (x >= 10) {
                res = res * 10 + x % 10;
            }else {
                res = res * 10 + x;
            }
            if (res >= Integer.MAX_VALUE || res <= Integer.MIN_VALUE){
                return 0;
            }
            x /= 10;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}