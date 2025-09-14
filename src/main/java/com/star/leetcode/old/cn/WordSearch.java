package star.leetcode.old.cn;

class WordSearch{
    //2025-05-26 09:47:57
    //单词搜索
    //编号：[79]
    
    public static void main(String[] args) {
        Solution solution = new WordSearch().new Solution();
        // TO TEST
        // board = [["A","B","C","E"],
        //          ["S","F","C","S"],
        //          ["A","D","E","E"]],
        //word = "SEE"
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean exist(char[][] board, String word) {

        boolean[][] used = new boolean[board.length][board[0].length];
        boolean exist = false;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    exist = exist || existCore(board, word, 0, i, j, used);
                }
            }
        }
        return exist;
    }

    public boolean existCore(char[][] board, String word, int index, int i, int j, boolean[][] used){
        if (index == word.length()){
            return true;
        }

        if (i < 0 || j < 0 || i == board.length || j == board[0].length || used[i][j]){
            return false;
        }

        if (word.charAt(index) != board[i][j]) {
            return false;
        }

        used[i][j] = true;
        boolean res = existCore(board, word, index+1, i+1,j, used) ||
                existCore(board, word, index+1, i-1, j, used) ||
                existCore(board, word, index+1, i, j-1, used) ||
                existCore(board, word, index+1, i, j+1, used);
        used[i][j] = false;

        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}