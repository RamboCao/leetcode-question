package star.leetcode.old.cn;

class RotateImage{
    //2025-05-25 14:23:25
    //旋转图像
    //编号：[48]
    
    public static void main(String[] args) {
        Solution solution = new RotateImage().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public void rotate(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int top = 0;
        int bottom = row - 1;
        while (top < bottom){
            // 交换
            for (int i = 0; i < col; i++) {
                int temp = matrix[top][i];
                matrix[top][i] = matrix[bottom][i];
                matrix[bottom][i] = temp;
            }
            top++;
            bottom--;
        }

        // 对角线交换
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}