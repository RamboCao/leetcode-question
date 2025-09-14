package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class PalindromePartitioning{
    //2025-07-03 21:01:16
    //分割回文串
    //编号：[131]
    
    public static void main(String[] args) {
        Solution solution = new PalindromePartitioning().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    private String s;
    private List<List<String>> ans = new ArrayList<>();
    private List<String> path = new ArrayList<>();
    public List<List<String>> partition(String s) {
        this.s = s;
        dfs(0);
        return ans;
    }

    public void dfs(int i){
        if (i == s.length()){
            ans.add(new ArrayList<>(path));
        }
        for(int j = i; j < s.length(); j++){
            if (isPalindrome(i, j)){
                String temp = s.substring(i, j+1);
                path.add(temp);
                dfs(j+1);
                path.remove(path.size()-1);
            }
        }
    }

    public boolean isPalindrome(int left, int right){
        while(left < right){
            if (s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
//leetcode submit region end(Prohibit modification and deletion)

}