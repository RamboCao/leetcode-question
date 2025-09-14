package star.leetcode.old.cn;

class CountingBits{
    //2025-06-04 13:11:58
    //比特位计数
    //编号：[338]
    
    public static void main(String[] args) {
        Solution solution = new CountingBits().new Solution();
        // TO TEST
        solution.test();
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] countBits(int n) {
        int[] result = new int[n+1];
        for (int i = 0; i <= n; i++){
            int count = 0;
            int num = i;
            while (num != 0){
                num = num & (num-1);
                count++;
            }
            result[i] = count;
        }
        return result;
    }

    public void test(){
        int num = 3;
        while (num != 0){
            num = num & (num-1);
            System.out.println(num);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}