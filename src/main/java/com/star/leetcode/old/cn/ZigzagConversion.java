package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

class ZigzagConversion{
    //2025-05-24 13:52:54
    //Z 字形变换
    //编号：[6]
    
    public static void main(String[] args) {
        Solution solution = new ZigzagConversion().new Solution();
        // TO TEST
        solution.convert("PAYPALISHIRING", 3);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public String convert(String s, int numRows) {
        if (numRows < 2){
            return s;
        }
        List<StringBuilder> temp = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            temp.add(new StringBuilder());
        }
        int flag = -1;
        int k = 0;
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < s.length(); i++){
            temp.get(k).append(s.charAt(i));
            if (k == 0 || k == numRows - 1){
                flag = -flag;
            }
            k += flag;
        }
        for (int i = 0; i < numRows; i++){
            res.append(temp.get(i).toString());
        }
        return res.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}