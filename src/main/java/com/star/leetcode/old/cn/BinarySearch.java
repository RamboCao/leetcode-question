package star.leetcode.old.cn;

class BinarySearch{
    //2025-06-10 15:27:50
    //二分查找
    //编号：[704]
    
    public static void main(String[] args) {
        Solution solution = new BinarySearch().new Solution();
        // TO TEST
        solution.search(new int[]{-1,0,3,5,9,12}, 13);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int search(int[] nums, int target) {
        int left = -1;
        int right = nums.length;
        while (left + 1 < right){
            int mid = (right - left) / 2 + left;
            if (nums[mid] >= target){
                right = mid;
            }else {
                left = mid;
            }
        }
        if (right == nums.length || nums[right] != target){
            return -1;
        }
        return right;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}