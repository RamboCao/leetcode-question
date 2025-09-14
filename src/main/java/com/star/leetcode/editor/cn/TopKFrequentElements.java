package star.leetcode.editor.cn;

import java.util.*;

class TopKFrequentElements{
    //2025-08-12 18:16:02
    //前 K 个高频元素
    //编号：[347]
    
    public static void main(String[] args) {
        Solution solution = new TopKFrequentElements().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for(int x : nums){
            cnt.put(x, cnt.getOrDefault(x, 0)+1);
        }
        int maxCnt = Collections.max(cnt.values());

        List<Integer>[] buckets = new ArrayList[maxCnt+1];
//        ArrayList[] buckets = new ArrayList[maxCnt+1];

        Arrays.setAll(buckets, i -> new ArrayList<>());

        for (Map.Entry<Integer, Integer> e : cnt.entrySet()){
            buckets[e.getValue()].add(e.getKey());
        }

        int[] ans = new int[k];
        int  j = 0;
        for(int i = maxCnt; i >= 0 && j < k; i--){
            for(int x : buckets[i]){
                ans[j++] = x;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}