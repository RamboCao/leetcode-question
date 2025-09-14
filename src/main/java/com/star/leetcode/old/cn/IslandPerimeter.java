package star.leetcode.old.cn;

import java.util.Arrays;

class IslandPerimeter{
    //2025-06-16 15:14:19
    //岛屿的周长
    //编号：[463]
    
    public static void main(String[] args) {
        Solution solution = new IslandPerimeter().new Solution();
        // TO TEST
        int[][] grid = new int[][]{{0,1,0,0},{1,1,1,0},{0,1,0,0},{1,1,0,0}};
        solution.islandPerimeter(grid);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int islandPerimeter(int[][] grid) {
        int x = grid.length;
        int y = grid[0].length;
        int ans = 0;
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                if (grid[i][j] == 1){
                    ans += islandPerimeterCore(grid, i, j);
                }
            }
        }
        return ans;
    }

    private int islandPerimeterCore(int[][] grid, int i, int j){
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == 0){
            return 0;
        }
        int res = 4;
        if (i + 1 < grid.length && grid[i+1][j] == 1){
            res -= 1;
        }
        if (i - 1 >= 0 && grid[i-1][j] == 1){
            res -= 1;
        }
        if (j + 1 < grid[0].length && grid[i][j+1] == 1){
            res -= 1;
        }
        if (j - 1 >= 0 && grid[i][j-1] == 1){
            res -= 1;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}