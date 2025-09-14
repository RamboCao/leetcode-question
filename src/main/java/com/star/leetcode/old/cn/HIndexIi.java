package star.leetcode.old.cn;

class HIndexIi{
    //2025-06-12 09:15:11
    //H 指数 II
    //编号：[275]
    
    public static void main(String[] args) {
        Solution solution = new HIndexIi().new Solution();
        // TO TEST
        solution.hIndex(new int[]{0});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int hIndex(int[] citations) {
        // 二分的范围可以优化为 [1, n]
        // 肯定有 0 篇论文的引用次数大于 0 所以 i = 0 回答必然为 是
        int n = citations.length;
        int left = 0;
        int right = n + 1;
        while (left + 1 < right){
            int mid = left + (right - left) / 2;
            if (citations[n - mid] >= mid){
                // 求最大, 所以左边都是满足的
                left = mid;
            }else {
                right = mid;
            }
        }
        // check 哪个，返回哪个
        return left;
    }


    }
//leetcode submit region end(Prohibit modification and deletion)

}