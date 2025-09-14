package star.leetcode.old.cn;

class MaximumNumberOfFishInAGrid{
    //2025-06-16 15:45:59
    //网格图中鱼的最大数目
    //编号：[2658]
    
    public static void main(String[] args) {
        Solution solution = new MaximumNumberOfFishInAGrid().new Solution();
        // TO TEST
        int[][] grid = new int[][]{{0,2,1,0},{4,0,0,3},{1,0,0,4},{0,3,2,0}};
        solution.findMaxFish(grid);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int findMaxFish(int[][] grid) {
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] > 0){
                    ans = Math.max(dfs(grid, i, j), ans);
                }
            }
        }
        return ans;
    }

    private int dfs(int[][] grid, int i, int j){
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == 0){
            return 0;
        }
        int temp = grid[i][j];
        grid[i][j] = 0;
         return temp + dfs(grid, i+1, j) + dfs(grid, i-1, j) + dfs(grid, i, j+1) + dfs(grid, i, j-1);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}