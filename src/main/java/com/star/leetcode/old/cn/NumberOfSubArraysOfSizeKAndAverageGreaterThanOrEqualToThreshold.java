package star.leetcode.old.cn;

class NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThreshold{
    //2025-06-06 15:52:58
    //大小为 K 且平均值大于等于阈值的子数组数目
    //编号：[1343]
    
    public static void main(String[] args) {
        Solution solution = new NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThreshold().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int len = arr.length;
        int sum = 0;
        int count = 0;
        for (int i = 0; i < len; i++) {
            sum += arr[i];
            if (i < k-1){
                continue;
            }
            int avg = sum / k;
            if (avg >= threshold){
                count++;
            }
            sum -= arr[i-k+1];
        }
        return count;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}