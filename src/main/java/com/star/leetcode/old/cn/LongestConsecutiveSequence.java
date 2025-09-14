package star.leetcode.old.cn;

import java.util.HashSet;
import java.util.Set;

class LongestConsecutiveSequence{
    //2025-05-28 21:20:18
    //最长连续序列
    //编号：[128]
    
    public static void main(String[] args) {
        Solution solution = new LongestConsecutiveSequence().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int longestConsecutive(int[] nums) {
        // 使用一个 hashSet 先将所有的数字放入
        // 遍历 set, 如果 set 中 num 存在, 那么向 num+1 遍历, 计算最大长度, 更新最大长度
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int maxLen = 0;
        for (int x : set){
            // 如果 x-1 存在，那么不需要遍历 x
            // 因为 从 x-1 开始遍历获得的长度一定大于从 x 遍历获得的长度
            if (set.contains(x-1)){
                continue;
            }
            int tempRes = 1;
            int y = x + 1;
            while (set.contains(y)){
                tempRes++;
                y+=1;
            }
            maxLen = Math.max(tempRes, maxLen);
        }
        return maxLen;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}