package star.leetcode.old.cn;

import java.util.*;

class GroupAnagrams{
    //2025-05-25 14:31:35
    //字母异位词分组
    //编号：[49]
    
    public static void main(String[] args) {
        Solution solution = new GroupAnagrams().new Solution();
        // TO TEST
        String[] strs = new String[] {"eat", "tea", "tan", "ate", "nat", "bat"};
        solution.groupAnagrams(strs);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // hash (k, v) -> eat, aet
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> cache = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            if (cache.containsKey(key)){
                List<String> list = new ArrayList<>(cache.get(key));
                list.add(str);
                cache.put(key, list);
            }else {
                List<String> temp = List.of(str);
                cache.put(key, temp);
            }
        }
        for (String s : cache.keySet()) {
            res.add(cache.get(s));
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}