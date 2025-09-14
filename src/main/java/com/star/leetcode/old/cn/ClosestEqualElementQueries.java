package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import java.util.List;

class ClosestEqualElementQueries{
    //2025-06-11 14:12:44
    //距离最小相等元素查询
    //编号：[3488]
    
    public static void main(String[] args) {
        Solution solution = new ClosestEqualElementQueries().new Solution();
        // TO TEST
        // 输入： nums = [1,3,1,4,1,3,2], queries = [0,3,5]
        // 输出： [2,-1,3]
        System.out.println(solution.solveQueries(new int[]{1,3,1,4,1,3,2}, new int[]{0,3,5}));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        Map<Integer, List<Integer>> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        // 添加两个辅助节点
        // p0 + n
        // p(size-1) - n
        // 第一个元素放到最后
        // 最后一个元素放到最前边
        // 1 3 2 | 1 3 1 4 1 3 2 | 1
        for (List<Integer> list : pos.values()){
            int p0 = list.get(0);
            list.add(0, list.get(list.size()-1) - nums.length);
            list.add(p0 + nums.length);
        }
        List<Integer> ans = new ArrayList<>();
        for (int query : queries) {
            int num = nums[query];
            List<Integer> indexList = pos.get(num);
            if (indexList.size() == 3){
                ans.add(-1);
            }else {
                int index = lowBound(indexList, query);
                ans.add(Math.min(query - indexList.get(index-1), indexList.get(index+1) - query));
            }
        }
        return ans;
    }

    @SuppressWarnings("all")
    private int lowBound(List<Integer> list, int target){
        int left = -1;
        int right = list.size();
        while (left + 1 < right){
            int mid = left + (right-left) / 2;
            if (list.get(mid) >= target){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}