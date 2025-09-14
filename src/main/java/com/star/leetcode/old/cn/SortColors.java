package star.leetcode.old.cn;

class SortColors{
    //2025-05-25 17:11:03
    //颜色分类
    //编号：[75]
    
    public static void main(String[] args) {
        Solution solution = new SortColors().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public void sortColors(int[] nums) {
        int p0 = 0;
        int p1 = 0;
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            nums[i] = 2;
            if(x <= 1){
                nums[p1++] = 1;
            }
            if (x == 0){
                nums[p0++] = 0;
            }
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}