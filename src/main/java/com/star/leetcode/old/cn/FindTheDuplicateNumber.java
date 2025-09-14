package star.leetcode.old.cn;

class FindTheDuplicateNumber{
    //2025-06-03 21:19:38
    //寻找重复数
    //编号：[287]
    
    public static void main(String[] args) {
        Solution solution = new FindTheDuplicateNumber().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int findDuplicate(int[] nums) {
        int len = nums.length;
        int n = len - 1;
        int left = -1;
        int right = n + 1;
        while (left + 1 < right){
            int count = 0;
            int mid = (right - left) / 2 + left;
            for(int x : nums){
                if (x <= mid){
                    count++;
                }
            }
            if (count > mid){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}