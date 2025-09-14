package star.leetcode.old.cn;

import java.util.HashMap;
import java.util.Map;

class MinimumWindowSubstring{
    //2025-06-08 22:19:53
    //最小覆盖子串
    //编号：[76]
    
    public static void main(String[] args) {
        Solution solution = new MinimumWindowSubstring().new Solution();
        // TO TEST
        System.out.println(solution.minWindow("wegdtzwabazduwwdysdetrrctotpcepalxdewzezbfewbabbseinxbqqplitpxtcwwhuyntbtzxwzyaufihclztckdwccpeyonumbpnuonsnnsjscrvpsqsftohvfnvtbphcgxyumqjzltspmphefzjypsvugqqjhzlnylhkdqmolggxvneaopadivzqnpzurmhpxqcaiqruwztroxtcnvhxqgndyozpcigzykbiaucyvwrjvknifufxducbkbsmlanllpunlyohwfsssiazeixhebipfcdqdrcqiwftutcrbxjthlulvttcvdtaiwqlnsdvqkrngvghupcbcwnaqiclnvnvtfihylcqwvderjllannflchdklqxidvbjdijrnbpkftbqgpttcagghkqucpcgmfrqqajdbynitrbzgwukyaqhmibpzfxmkoeaqnftnvegohfudbgbbyiqglhhqevcszdkokdbhjjvqqrvrxyvvgldtuljygmsircydhalrlgjeyfvxdstmfyhzjrxsfpcytabdcmwqvhuvmpssingpmnpvgmpletjzunewbamwiirwymqizwxlmojsbaehupiocnmenbcxjwujimthjtvvhenkettylcoppdveeycpuybekulvpgqzmgjrbdrmficwlxarxegrejvrejmvrfuenexojqdqyfmjeoacvjvzsrqycfuvmozzuypfpsvnzjxeazgvibubunzyuvugmvhguyojrlysvxwxxesfioiebidxdzfpumyon", "ozgzyywxvtublcl"));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public String minWindow(String s, String t) {
        int[] cntT = new int[128];
        for (int i = 0; i < t.length(); i++) {
            cntT[t.charAt(i)]++;
        }
        int minLen = Integer.MAX_VALUE;
        int[] cntS = new int[128];
        int left = 0;
        int begin = -1;
        int end = s.length();
        for (int right = 0; right < s.length(); right++) {
            char in = s.charAt(right);
            cntS[in]++;
            while (isCover(cntS, cntT)){
                if (right - left < end - begin){
                    begin = left;
                    end = right;
                }
                char out = s.charAt(left);
                cntS[out]--;
                left++;
            }
        }
        return begin < 0 ? "" : s.substring(begin, end+1);
    }

    public boolean isCover(int[] s, int[] t){
        for (int i = 'a'; i <= 'z'; i++) {
            if (s[i] < t[i]){
                return false;
            }
        }
        for (int i = 'A'; i <= 'Z'; i++) {
            if (s[i] < t[i]){
                return false;
            }
        }
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}