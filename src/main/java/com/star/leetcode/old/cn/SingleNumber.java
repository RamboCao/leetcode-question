package star.leetcode.old.cn;

class SingleNumber{
    //2025-05-28 21:48:05
    //只出现一次的数字
    //编号：[136]
    
    public static void main(String[] args) {
        Solution solution = new SingleNumber().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for (int num : nums){
            res = res ^ num;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}