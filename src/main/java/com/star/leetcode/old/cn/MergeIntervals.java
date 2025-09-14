package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class MergeIntervals{
    //2025-05-25 16:18:00
    //合并区间
    //编号：[56]
    
    public static void main(String[] args) {
        Solution solution = new MergeIntervals().new Solution();
        // TO TEST
        int[][] intervals = new int[][]{{1,3},{2,6},{8,10},{15,18}};
        solution.merge(intervals);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if (o1[0] == o2[0]) {
                    return o1[1] - o2[1];
                }else {
                    return o1[0] - o2[0];
                }
            }
        });
        int[] base = intervals[0];
        for (int i = 1; i < intervals.length; i++){
            if (base[1] >= intervals[i][0]) {
                // 合并
                if (base[1] > intervals[i][1]){
                    base = new int[]{base[0], base[1]};
                } else {
                    base = new int[]{base[0], intervals[i][1]};
                }
            }else {
                res.add(base);
                base = intervals[i];
            }
        }
        int[][] resArray = new int[res.size() + 1][];
        for (int i = 0; i < res.size(); i++) {
            resArray[i] = res.get(i);
        }
        resArray[res.size()] = base;
        return resArray;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}