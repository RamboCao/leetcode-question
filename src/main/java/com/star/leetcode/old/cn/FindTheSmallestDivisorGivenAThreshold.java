package star.leetcode.old.cn;

class FindTheSmallestDivisorGivenAThreshold{
    //2025-05-26 22:59:59
    //使结果不超过阈值的最小除数
    //编号：[1283]
    
    public static void main(String[] args) {
        Solution solution = new FindTheSmallestDivisorGivenAThreshold().new Solution();
        // TO TEST
        System.out.println(solution.smallestDivisor(new int[]{1,2,5,9}, 6));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        // 枚举一下除数 m
        // m 最小值为 1, 此时 nums 元素除以 1 之后得到和是最大的
        // m 最大值设置为数组里的最大值, 此时 nums 元素处于 m 之后得到的值是最小的
        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        int left = 0;
        int right = max;
        while(left + 1 < right){
            int mid = left + (right - left) / 2;
            if(sum(nums, mid) > threshold){
                left = mid;
            }else{
                right = mid;
            }
        }
        return right;
    }

        public int sum(int[] nums, int d){
            int sum = 0;
            for(int x : nums){
                sum += (x - 1) / d + 1;
//                if (x % d != 0){
//                    sum++;
//                }
            }
            return sum;
        }
}
//leetcode submit region end(Prohibit modification and deletion)

}