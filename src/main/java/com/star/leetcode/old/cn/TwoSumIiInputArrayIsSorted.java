package star.leetcode.old.cn;

class TwoSumIiInputArrayIsSorted{
    //2025-05-22 22:52:10
    //两数之和 II - 输入有序数组
    //编号：[167]
    
    public static void main(String[] args) {
        Solution solution = new TwoSumIiInputArrayIsSorted().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            if (numbers[left] + numbers[right] == target){
                return new int[]{left + 1, right + 1};
            }else if (numbers[left] + numbers[right] > target){
                right--;
            }else {
                left++;
            }
        }
        return new int[0];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}