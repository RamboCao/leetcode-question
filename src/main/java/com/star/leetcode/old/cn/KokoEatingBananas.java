package star.leetcode.old.cn;

class KokoEatingBananas{
    //2025-06-11 21:12:46
    //爱吃香蕉的珂珂
    //编号：[875]
    
    public static void main(String[] args) {
        Solution solution = new KokoEatingBananas().new Solution();
        // TO TEST
        System.out.println(solution.minEatingSpeed(new int[]{805306368,805306368,805306368}, 1000000000));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for (int pile : piles){
            max = Math.max(max, pile);
        }
        int left = 0;
        int right = max;
        while (left + 1 < right){
            int mid = left + (right - left) / 2;
            if (check(piles, mid, h)){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }

    private boolean check(int[] piles, int mid, int h) {
        long cnt = 0;
        for (int pile : piles){
            if (pile > mid){
                cnt += pile / mid;
                if (pile % mid != 0){
                    cnt+=1;
                }
            }else {
                cnt += 1;
            }
        }
        return cnt <= h;
    }

//    private boolean check(int[] piles, int mid, int h) {
//        int sum = piles.length;
//        for (int pile : piles){
//            sum += (pile - 1) / mid;
//            if (sum > h){
//                return false;
//            }
//        }
//        return true;
//    }


    }
//leetcode submit region end(Prohibit modification and deletion)

}