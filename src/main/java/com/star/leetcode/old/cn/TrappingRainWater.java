package star.leetcode.old.cn;

class TrappingRainWater{
    //2025-05-24 11:47:38
    //接雨水
    //编号：[42]
    //
    
    public static void main(String[] args) {
        Solution solution = new TrappingRainWater().new Solution();
        // TO TEST
        // height = [0,1,0,2,1,0,1,3,2,1,2,1]
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
//    public int trap(int[] height) {
//        int len = height.length;
//        int[] leftMax = new int[len];
//        int[] rightMax = new int[len];
//        int lMax = 0;
//        int rMax = 0;
//        for (int i = 0; i < len; i++) {
//            int max = Math.max(height[i], lMax);
//            leftMax[i] = max;
//            lMax = max;
//        }
//        for (int j = len - 1; j >= 0; j--){
//            int max = Math.max(height[j], rMax);
//            rightMax[j] = max;
//            rMax = max;
//        }
//        int res = 0;
//        for (int i = 0; i < len; i++) {
//            res += Math.min(leftMax[i], rightMax[i]) - height[i];
//        }
//        return res;
//    }
    public int trap(int[] height) {
        int len = height.length;
        int res = 0;
        int left = 0;
        int right = len - 1;
        int lMax = height[left];
        int rMax = height[right];

        while (left < right){
           lMax = Math.max(lMax, height[left]);
           rMax = Math.max(rMax, height[right]);
           if (lMax > rMax) {
               // 计算 right 的值
               res += (rMax - height[right]);
               right--;
           }else {
               res += (lMax - height[left]);
               left++;
           }
        }

        return res;

    }
}
//leetcode submit region end(Prohibit modification and deletion)

}