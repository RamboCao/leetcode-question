package star.leetcode.old.cn;

import java.util.ArrayList;
import java.util.List;

class RestoreIpAddresses{
    //2025-06-30 21:46:42
    //复原 IP 地址
    //编号：[93]
    
    public static void main(String[] args) {
        Solution solution = new RestoreIpAddresses().new Solution();
        // TO TEST
        solution.restoreIpAddresses("2312312312");
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    private String s;
    private List<String> temp = new ArrayList<>();
    private List<String> ans = new ArrayList<>();
    public List<String> restoreIpAddresses(String s) {
        this.s = s;
        dfs(0, 0);
        return ans;
    }

    public void dfs(int index, int start){
        if (index < s.length() && temp.size() == 4){
            return;
        }
        if (temp.size() + s.length() - index < 4) {
            return;
        }
        if (s.length() == index && temp.size() == 4){
            ans.add(String.join(".", new ArrayList<>(temp)));
            return;
        }

        if (index < s.length() - 1) {
            dfs(index+1, start);
        }

        String node = s.substring(start, index+1);
        if (isValid(node)) {
            temp.add(node);
            dfs(index+1, index+1);
            temp.remove(temp.size()-1);
        }


    }

    public boolean isValid(String node){
        long num = Long.parseLong(node);
        if ("0".equals(node) || (node.charAt(0) != '0' && num >= 0 && num <= 255)){
            return true;
        }
        return false;
    }

        /**
         * 从答案的角度看
         * @param index
         */
//        public void dfs(int index){
//            if (s.length() == index && temp.size() == 4){
//                ans.add(String.join(".", new ArrayList<>(temp)));
//                return;
//            }
//            for(int i = index; i < s.length() && i < index + 3; i++){
//                if (temp.size() == 4 && index < s.length() ||
//                        (temp.size() + s.length() - index < 4)) {
//                    break;
//                }
//                String node = s.substring(index, i+1);
//                if (isValid(node)){
//                    temp.add(node);
//                    dfs(i+1);
//                    temp.remove(temp.size()-1);
//                }
//            }

//        }
}
//leetcode submit region end(Prohibit modification and deletion)

}