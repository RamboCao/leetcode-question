package star.leetcode.old.cn;

class FindTheKThCharacterInStringGameI{
    //2025-07-03 20:42:33
    //找出第 K 个字符 I
    //编号：[3304]
    
    public static void main(String[] args) {
        Solution solution = new FindTheKThCharacterInStringGameI().new Solution();
        // TO TEST
        solution.kthCharacter(500);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public char kthCharacter(int k) {
        StringBuilder s = new StringBuilder("a");
        int count = 0;
        while (count <= k){
            StringBuilder temp = new StringBuilder();
            for(char c : s.toString().toCharArray()){
                temp.append((char) ((int) c + 1) );
                count++;
            }
            s.append(temp);
            System.out.println(s.toString());
        }
        return s.charAt(k-1);
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}