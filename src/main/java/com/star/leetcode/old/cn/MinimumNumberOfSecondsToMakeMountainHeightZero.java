//package star.leetcode.old.cn;
//
//class MinimumNumberOfSecondsToMakeMountainHeightZero{
//    //2025-06-11 22:24:26
//    //移山所需的最少秒数
//    //编号：[3296]
//
//    public static void main(String[] args) {
//        Solution solution = new MinimumNumberOfSecondsToMakeMountainHeightZero().new Solution();
//        // TO TEST
//    }
//
//    //leetcode submit region begin(Prohibit modification and deletion)
//class Solution {
//    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
//        // 二分秒数
//        int max = 0;
//        for (int t : workerTimes){
//            max = Math.max(max, t);
//        }
//        int left = 0;
//        int right = 0;
//        for (int i = 1; i <= mountainHeight; i++) {
//            right += max * i;
//        }
//        while (left + 1 < right){
//            int mid = left + (right - left) / 2;
//            if (check(workerTimes, mountainHeight, mid)){
//                right = mid;
//            }else {
//                left = mid;
//            }
//        }
//        return right;
//    }
//
//    private boolean check(int[] workerTimes, int mountainHeight, int mid) {
//        return true;
//    }
//    }
////leetcode submit region end(Prohibit modification and deletion)
//
//}