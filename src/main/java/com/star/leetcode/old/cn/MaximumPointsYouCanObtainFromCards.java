package star.leetcode.old.cn;

class MaximumPointsYouCanObtainFromCards{
    //2025-06-06 20:35:46
    //可获得的最大点数
    //编号：[1423]
    
    public static void main(String[] args) {
        Solution solution = new MaximumPointsYouCanObtainFromCards().new Solution();
        // TO TEST
        solution.maxScore(new int[]{1,2,3,4,5,6,1}, 3);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int n = cardPoints.length;
        int m = n - k;
        for (int i = 0; i < m; i++) {
            sum += cardPoints[i];
        }

        int total = sum;
        int minSum = sum;
        for (int i = m; i < n; i++) {
            total += cardPoints[i];
            sum += cardPoints[i] - cardPoints[i-m];
            minSum = Math.min(minSum, sum);
        }
        return total - minSum;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}