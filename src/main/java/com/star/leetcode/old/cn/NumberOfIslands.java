package star.leetcode.old.cn;

class NumberOfIslands{
    //2025-06-01 13:23:05
    //岛屿数量
    //编号：[200]
    
    public static void main(String[] args) {
        Solution solution = new NumberOfIslands().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int res = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j]== '1'){
                    res++;
                    numIslandsCore(grid, i, j);
                }
            }
        }
        return res;
    }

    public void numIslandsCore(char[][] grid, int row, int col){

        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length){
            return;
        }

        if (grid[row][col] == '0'){
            return;
        }

        grid[row][col] = '0';
        numIslandsCore(grid, row+1, col);
        numIslandsCore(grid, row-1, col);
        numIslandsCore(grid, row, col+1);
        numIslandsCore(grid, row, col-1);


    }
}
//leetcode submit region end(Prohibit modification and deletion)

}