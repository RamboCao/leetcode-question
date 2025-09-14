package star.leetcode.old.cn;

import java.util.Arrays;
import java.util.Comparator;

class MostBeautifulItemForEachQuery{
    //2025-06-11 16:06:22
    //每一个查询的最大美丽值
    //编号：[2070]

    public static void main(String[] args) {
        Solution solution = new MostBeautifulItemForEachQuery().new Solution();
        // TO TEST
        int[][] items = new int[][]{{193, 732}, {781, 962}, {864, 954}, {749, 627}, {136, 746}, {478, 548}, {640, 908}, {210, 799}, {567, 715}, {914, 388}, {487, 853}, {533, 554}, {247, 919}, {958, 150}, {193, 523}, {176, 656}, {395, 469}, {763, 821}, {542, 946}, {701, 676}};
        int[] queries = new int []{885,1445,1580,1309,205,1788,1214,1404,572,1170,989,265,153,151,1479,1180,875,276,1584};
        System.out.println(Arrays.toString(solution.maximumBeauty(items, queries)));
    }

    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        Arrays.sort(items, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if (o1[0] == o2[0]){
                    return o1[1] - o2[1];
                };
                return o1[0] - o2[0];
            }
        });
        for (int i = 1; i < items.length; i++) {
            items[i][1] = Math.max(items[i-1][1], items[i][1]);
        }
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int i1 = lowBound(items, queries[i]+1) - 1;
            if (i1 < 0){
                ans[i] = 0;
            }else {
                ans[i] = items[i1][1];
            }
        }
        return ans;
    }
    @SuppressWarnings("all")
    private int lowBound(int[][] nums, int target){
        int l = -1;
        int r = nums.length;
        while (l+1 < r){
            int mid = (r-l) / 2 + l;
            if (nums[mid][0] >= target){
                r = mid;
            }else {
                l = mid;
            }
        }
        return r;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}