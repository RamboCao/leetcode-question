package star.leetcode.old.cn;

class CapacityToShipPackagesWithinDDays{
    //2025-06-11 20:00:54
    //在 D 天内送达包裹的能力
    //编号：[1011]
    
    public static void main(String[] args) {
        Solution solution = new CapacityToShipPackagesWithinDDays().new Solution();
        // TO TEST
        solution.shipWithinDays(new int[]{1,2,3,4,5,6,7,8,9,10}, 5);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int sum = 0;
        for(int num : weights){
            sum += num;
        }
        int left = -1;
        int right = sum + 1;
        while (left + 1 < right){
            int mid = left + (right - left) / 2;
            if (check(weights, days, mid)){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }

    private boolean check(int[] nums, int days, int target){
        int cnt = 1;
        int sum = 0;
        for (int num : nums) {
            if (num > target){
                return false;
            }
            if (sum + num > target) {
                cnt += 1;
                sum = num;
            }else {
                sum += num;
            }
            if (cnt > days){
                return false;
            }
        }
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}