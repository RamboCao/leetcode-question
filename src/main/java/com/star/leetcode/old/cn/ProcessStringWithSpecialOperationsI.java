package star.leetcode.old.cn;

class ProcessStringWithSpecialOperationsI{
    //2025-07-14 22:53:34
    //用特殊操作处理字符串 I
    //编号：[3612]
    
    public static void main(String[] args) {
        Solution solution = new ProcessStringWithSpecialOperationsI().new Solution();
        // TO TEST
        solution.processStr("a#b%*");
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
        public String processStr(String s) {
            StringBuilder sb = new StringBuilder();
            for(char c : s.toCharArray()){
                if(c >= 'a' && c <= 'z'){
                    sb.append(c);
                }else if (c == '*' && !sb.isEmpty()){
                    sb.deleteCharAt(sb.length() - 1);
                }else if (c == '#' && !sb.isEmpty()){
                    sb.append(sb.toString() );
                }else if (c == '%' && !sb.isEmpty()){
                    sb.reverse();
                }
            }
            return sb.toString();
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}