package star.leetcode.old.cn;

class MajorityElement{
    //2025-05-31 18:05:25
    //多数元素
    //编号：[169]
    
    public static void main(String[] args) {
        Solution solution = new MajorityElement().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int temp = -1;
        for(int num : nums){
            if (count == 0){
                temp = num;
                count++;
            }else if (num == temp){
                count++;
            }else {
                count--;
            }
        }
        return temp;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}