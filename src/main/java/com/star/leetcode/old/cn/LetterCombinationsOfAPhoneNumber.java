package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class LetterCombinationsOfAPhoneNumber{
    //2025-05-24 15:51:32
    //电话号码的字母组合
    //编号：[17]
    
    public static void main(String[] args) {
        Solution solution = new LetterCombinationsOfAPhoneNumber().new Solution();
        // TO TEST
        System.out.println(solution.letterCombinations("4"));

    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    private List<String> res = new ArrayList<>();
    String[] rel = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if (digits.isBlank()){
            return res;
        }
        letterCombinationsCore(digits, 0, new StringBuilder());
        return res;
    }

    private void letterCombinationsCore(String digits, int index, StringBuilder temp) {
        if (temp.length() == digits.length()){
            res.add(temp.toString());
            return;
        }
        String number2Char = rel[digits.charAt(index) - '0'];
        for (Character c : number2Char.toCharArray()){
            temp.append(c.toString());
            letterCombinationsCore(digits, index + 1, temp);
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}