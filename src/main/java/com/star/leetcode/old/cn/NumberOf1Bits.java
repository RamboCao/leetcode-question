package star.leetcode.old.cn;

class NumberOf1Bits{
    //2025-05-22 22:35:41
    //位1的个数
    //编号：[191]
    
    public static void main(String[] args) {
        Solution solution = new NumberOf1Bits().new Solution();
        // TO TEST
        solution.hammingWeight(11);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while(n > 0){
            n = n & (n-1);
            count++;
        }
        return count;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}