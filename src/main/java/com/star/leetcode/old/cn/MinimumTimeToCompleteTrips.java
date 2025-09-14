package star.leetcode.old.cn;

class MinimumTimeToCompleteTrips{
    //2025-06-11 17:03:23
    //完成旅途的最少时间
    //编号：[2187]
    
    public static void main(String[] args) {
        Solution solution = new MinimumTimeToCompleteTrips().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long max = Long.MIN_VALUE;
        for (int t : time){
            max = Math.max(t, max);
        }

        long left = 0;
        long right = (max * totalTrips) + 1;
        while (left + 1 < right){
            long mid = left + (right - left) / 2;
            if (check(time, mid, totalTrips)){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;

    }

    public boolean check(int[] time, long mid, int totalTrips){
        long sum = 0;
        for (int j : time) {
            sum += mid / j;
            if (sum >= totalTrips) {
                return true;
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}