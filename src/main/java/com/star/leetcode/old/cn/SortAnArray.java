package star.leetcode.old.cn;

import java.util.Random;

class SortAnArray{
    //2025-08-05 18:43:11
    //排序数组
    //编号：[912]
    
    public static void main(String[] args) {
        Solution solution = new SortAnArray().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        private static final Random random = new Random();
    public int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length-1);
        return nums;
    }

    public void quickSort(int[] nums, int left, int right){
        if (left >= right){
            return;
        }
        int index = pivot(nums, left, right);
        quickSort(nums, left, index-1);
        quickSort(nums, index+1, right);
    }

    public int pivot(int[] nums, int left, int right){
        int rIndex = random.nextInt(right-left+1)  + left;
        swap(nums, left, rIndex);
        int pivot = nums[left];
        int j = left;
        for(int i = left + 1; i <= right; i++){
            if (pivot > nums[i]){
                j++;
                swap(nums, i, j);
            }
        }
        swap(nums, left, j);
        return j;
    }

    public void swap(int[] nums, int left, int right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}