package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class GenerateParentheses{
    //2025-05-24 21:02:31
    //括号生成
    //编号：[22]
    
    public static void main(String[] args) {
        Solution solution = new GenerateParentheses().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {



    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        dfs(0, n, 0, ans, sb);
        return ans;
    }

    public void dfs(int i, int n, int open, List<String> ans,  StringBuilder sb){
        if (i == 2 * n){
            ans.add(sb.toString());
            return;
        }
        if (open < n){
            sb.append("(");
            dfs(i+1, n, open + 1, ans, sb);
            sb.deleteCharAt(sb.length()-1);
        }
        if (open > i - open){
            sb.append(")");
            dfs(i+1, n, open, ans, sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}