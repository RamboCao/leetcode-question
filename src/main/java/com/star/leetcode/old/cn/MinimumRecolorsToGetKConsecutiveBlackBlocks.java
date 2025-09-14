package star.leetcode.old.cn;

class MinimumRecolorsToGetKConsecutiveBlackBlocks{
    //2025-06-06 16:57:45
    //得到 K 个黑块的最少涂色次数
    //编号：[2379]
    
    public static void main(String[] args) {
        Solution solution = new MinimumRecolorsToGetKConsecutiveBlackBlocks().new Solution();
        // TO TEST
        solution.minimumRecolors("WBBWWBBWBW", 7);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int minimumRecolors(String blocks, int k) {
        int min = Integer.MAX_VALUE;
        int count = 0;
        char[] words = blocks.toCharArray();
        for (int i = 0; i < words.length; i++) {
            if (words[i] == 'W') {
                count++;
            }
            if (i < k-1){
                continue;
            }
            min = Math.min(count, min);
            if (words[i - k + 1] == 'W'){
                count--;
            }
        }
        return min;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}