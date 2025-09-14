package star.leetcode.old.cn;

class FirstMissingPositive{
    //2025-06-28 21:56:15
    //缺失的第一个正数
    //编号：[41]
    
    public static void main(String[] args) {
        Solution solution = new FirstMissingPositive().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int firstMissingPositive(int[] nums) {
        int len = nums.length;
        for(int i = 0; i < len; i++){
            while(nums[i] >= 1 && nums[i] <= len && nums[nums[i]-1] != nums[i]){
                swap(nums, i, nums[i]-1);
            }
        }
        for(int i = 0; i < len; i++){
            // 1 是放在 index = 0 的位置
            if(nums[i] != i+1){
                return i+1;
            }
        }
        return len+1;
    }

    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}