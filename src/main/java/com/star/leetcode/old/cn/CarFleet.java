package star.leetcode.old.cn;

import java.util.*;

class CarFleet{
    //2025-06-13 09:20:33
    //车队
    //编号：[853]
    
    public static void main(String[] args) {
        Solution solution = new CarFleet().new Solution();
        // TO TEST

    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[][] takes = new double[n][2];
        for (int i = 0; i < n; i++) {
            takes[i][0] = position[i];
            takes[i][1] = (target - position[i]) / (double) speed[i];
        }
        Arrays.sort(takes, new Comparator<double[]>() {
            @Override
            public int compare(double[] o1, double[] o2) {
                return (int) (o1[0]-o2[0]);
            }
        });
        Stack<double[]> stack = new Stack<>();
        for (int i = 0; i < n; i++){
            double x = takes[i][1];
            //i 之前的车手比 i 块，那么他们会组成一个车队，这里的快指的是所用的时间比较小
            while (!stack.isEmpty() && x >= stack.peek()[1]){
                stack.pop();
            }
            stack.push(takes[i]);
        }
        List<Integer> ans = new ArrayList<>();

        return stack.size();
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}