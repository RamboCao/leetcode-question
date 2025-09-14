package star.leetcode.old.cn;

import java.util.*;

class RangeFrequencyQueries{
    //2025-06-11 11:11:41
    //区间内查询数字的频率
    //编号：[2080]
    
    public static void main(String[] args) {
//        Solution solution = new RangeFrequencyQueries().new Solution();
        // TO TEST
//        测试用例:["RangeFreqQuery","query","query","query","query","query"]
//			[[[3,4,5,3,3,2,2,2,5,4]],[2,6,3],[5,6,5],[1,6,2],[0,2,3],[5,6,4]]
        //[null,2,0,2,1,0]
        int[] nums = new int[]{3,4,5,3,3,2,2,2,5,4};
        RangeFreqQuery rangeFreqQuery = new RangeFreqQuery(nums);
        System.out.println(rangeFreqQuery.query(2, 6, 3));
        System.out.println(rangeFreqQuery.query(5, 6, 5));
        System.out.println(rangeFreqQuery.query(1, 6, 2));
        System.out.println(rangeFreqQuery.query(0, 2, 3));
        System.out.println(rangeFreqQuery.query(5, 6, 4));

    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
 static class RangeFreqQuery {

    private Map<Integer, List<Integer>> pos = new HashMap<>();
    public RangeFreqQuery(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            pos.computeIfAbsent(arr[i], r -> new ArrayList<>()).add(i);
        }
        // 将值按照 index 排序，放入到 List<> 中，此时每个数字对应的 index 有序
    }
    
    public int query(int left, int right, int value) {
        // 将值按照 index 排序，放入到 List<> 中，此时每个数字对应的 index 有序
        // index >= left && index <= right
        List<Integer> indexList = pos.getOrDefault(value, new ArrayList<>());
        int l = lowBound(indexList, left);
        if (l == indexList.size()){
            return 0;
        }
        int r = lowBound(indexList,right + 1) - 1;
        return r - l + 1;
    }

    private int lowBound(List<Integer> nums, int index){
        int from = - 1;
        int to = nums.size();
        while (from + 1 < to){
            int mid = from + (to - from) / 2;
            if (nums.get(mid) >= index){
                to = mid;
            }else {
                from = mid;
            }
        }
        return to;
    }


}

/**
 * Your RangeFreqQuery object will be instantiated and called as such:
 * RangeFreqQuery obj = new RangeFreqQuery(arr);
 * int param_1 = obj.query(left,right,value);
 */
//leetcode submit region end(Prohibit modification and deletion)

}