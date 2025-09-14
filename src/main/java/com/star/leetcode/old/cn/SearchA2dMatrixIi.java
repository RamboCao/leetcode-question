package star.leetcode.old.cn;

class SearchA2dMatrixIi{
    //2025-06-03 16:11:21
    //搜索二维矩阵 II
    //编号：[240]
    
    public static void main(String[] args) {
        Solution solution = new SearchA2dMatrixIi().new Solution();
        // TO TEST
        //matrix =
        // [[1,4,7,11,15],
        // [2,5,8,12,19],
        // [3,6,9,16,22],
        // [10,13,14,17,24],
        // [18,21,23,26,30]], target = 5
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        int i = 0;
        int j = col - 1;
        while (i < row && j >= 0){
            if (matrix[i][j] == target){
                return true;
            }else if(matrix[i][j] > target) {
                j--;
            }else {
                i++;
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}