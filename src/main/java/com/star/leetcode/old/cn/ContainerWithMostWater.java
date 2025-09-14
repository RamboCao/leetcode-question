package star.leetcode.old.cn;

class ContainerWithMostWater{
    //2025-05-24 11:12:15
    //盛最多水的容器
    //编号：[11]
    
    public static void main(String[] args) {
        Solution solution = new ContainerWithMostWater().new Solution();
        // TO TEST
        // [1,8,6,2,5,4,8,3,7] 49
        // 双指针遍历, 左边向右移动, 右边向左移动
        solution.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7});
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        int min = 0;
        int t = 0;
        while (left < right) {
            if (height[left] < height[right]){
                min = height[left];
                t = min * (right - left);
                left++;
                while (left < right && height[left] < min){
                    left++;
                }
            } else {
                min = height[right];
                t = min * (right - left);
                right--;
                while (right > left && height[right] < min){
                    right--;
                }
            }

            if (t > maxArea){
                maxArea = t;
            }
        }
        return maxArea;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}