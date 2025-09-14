package star.leetcode.old.cn;

class RangeSumQueryImmutable{
    //2025-06-23 11:21:36
    //区域和检索 - 数组不可变
    //编号：[303]
    
    public static void main(String[] args) {
//        Solution solution = new RangeSumQueryImmutable().new Solution();
        // TO TEST
        //[[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]
        // 0 -2 0 1 -4 -2 -3
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class NumArray {

    private int[] sum = new int[10001];

    public NumArray(int[] nums) {
        sum[0] = 0;
        for(int i = 1; i <= nums.length; i++){
            sum[i] += sum[i-1] + nums[i-1];
        }
    }
    
    public int sumRange(int left, int right) {
        return sum[right+1] - sum[left];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
//leetcode submit region end(Prohibit modification and deletion)

}