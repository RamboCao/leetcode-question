package star.leetcode.old.cn;

class MaximumCandiesAllocatedToKChildren{
    //2025-06-12 10:35:27
    //每个小孩最多能分到多少糖果
    //编号：[2226]
    
    public static void main(String[] args) {
        Solution solution = new MaximumCandiesAllocatedToKChildren().new Solution();
        // TO TEST
        System.out.println(solution.maximumCandies(new int[]{1, 2, 3}, 4));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maximumCandies(int[] candies, long k) {
        // [0 - min(candies)]

        int max = Integer.MIN_VALUE;
        for (int num : candies){
            max = Math.max(max, num);
        }
        long left = 0;
        long right = max + 1;
        while (left + 1 < right){
            long mid = (right - left) / 2 + left;
            if (check(candies, k, mid)){
                left = mid;
            }else{
                right = mid;
            }
        }
        return (int) left;
    }

    private boolean check(int[] candies, long k, long mid){
        long cnt = 0;
        for (int num : candies){
            cnt += num / mid;
        }
        return cnt >= k;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}