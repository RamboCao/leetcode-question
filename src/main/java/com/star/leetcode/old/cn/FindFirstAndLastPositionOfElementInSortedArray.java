package star.leetcode.old.cn;

class FindFirstAndLastPositionOfElementInSortedArray{
    //2025-05-25 13:24:15
    //在排序数组中查找元素的第一个和最后一个位置
    //编号：[34]
    
    public static void main(String[] args) {
        Solution solution = new FindFirstAndLastPositionOfElementInSortedArray().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lower = lowBound1(nums, target);
        if (lower >= nums.length || nums[lower] != target){
            return new int[]{-1,-1};
        }
        int upper = lowBound1(nums, target+1) - 1;
        return new int[]{lower, upper};
    }

    public int lowBound1(int[] nums, int target){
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
        return right;
    }








    public int lowBound(int[] nums, int target){
        int left = 0;
        int right = nums.length - 1;
        // [left, right]
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return left;
    }

    // 左闭右开
    public int lowBound2(int[] nums, int target){
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = (right - left) / 2 + left;
            if (nums[mid] > target) {
                left = mid + 1;
            }else {
                right = mid;
            }
        }
        // 此时 left == right
        return left;
    }

    // 左开右开区间
    public int lowBound3(int[] nums, int target){
        int left = -1;
        int right = nums.length;
        while (left + 1 < right) {
            int mid = (right - left) / 2 + left;
            if (nums[mid] < target) {
                left = mid;
            }else {
                right = mid;
            }
        }
        return right;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}