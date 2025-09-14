package star.leetcode.old.cn;

class CountNumberOfTexts{
    //2025-06-16 22:18:45
    //统计打字方案数
    //编号：[2266]
    
    public static void main(String[] args) {
        Solution solution = new CountNumberOfTexts().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    private static int MOD = 1000000007;
    private static int MX = 100001;
    private static final long[] f = new long[MX];
    private static final long[] g = new long[MX];
    private static boolean done = false;

    public void init(){
        if(done){
            return;
        }
        done = true;
        f[0] = g[0] = 1;
        f[1] = g[1] = 1;
        f[2] = g[2] = 2;
        f[3] = g[3] = 4;
        for (int i = 4; i < MX; i++) {
            f[i] = (f[i-1] + f[i-2] + f[i-3]) % MOD;
            g[i] = (g[i-1] + g[i-2] + g[i-3] + g[i-4]) % MOD;
        }
    }

    public int countTexts(String pressedKeys) {
        init();
        long ans = 1;
        int cnt = 0;
        int len = pressedKeys.length();
        char[] words = pressedKeys.toCharArray();
        for (int i = 0; i < len; i++) {
            char c = words[i];
            cnt++;
            if (i == len - 1 || c != words[i+1]){
                ans = ans * (c != '7' && c != '9' ? f[cnt] : g[cnt]) % MOD;
                cnt = 0;
            }
        }
        return (int) ans;
    }

}
//leetcode submit region end(Prohibit modification and deletion)

}