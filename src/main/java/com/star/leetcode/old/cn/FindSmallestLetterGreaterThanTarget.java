package star.leetcode.old.cn;

class FindSmallestLetterGreaterThanTarget{
    //2025-06-10 15:35:42
    //寻找比目标字母大的最小字母
    //编号：[744]
    
    public static void main(String[] args) {
        Solution solution = new FindSmallestLetterGreaterThanTarget().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left = -1;
        int right = letters.length;
        while (left + 1 < right){
            int mid = (right + left) / 2;
            if (letters[mid] <= target){
                 left = mid;
            }else {
                right = mid;
            }
        }
        if (right == letters.length){
            return letters[0];
        }
        return letters[right];
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}