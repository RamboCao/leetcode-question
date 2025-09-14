package star.leetcode.old.cn;

class SearchInRotatedSortedArray{
    //2025-05-25 11:36:34
    //搜索旋转排序数组
    //编号：[33]
    
    public static void main(String[] args) {
        Solution solution = new SearchInRotatedSortedArray().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target) {
                return mid;
            }else if(nums[mid] > target) {
                if (nums[left] > target) {
                    left = mid + 1;
                }else {
                    right = mid - 1;
                }
            }else{
                if (nums[right] > target) {
                    left = mid + 1;
                }else {
                    return -1;
                }
            }
        }
        return -1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}