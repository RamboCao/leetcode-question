package star.leetcode.old.cn;

class LinkedListCycle{
    //2025-05-28 21:51:15
    //环形链表
    //编号：[141]
    
    public static void main(String[] args) {
        Solution solution = new LinkedListCycle().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 */

class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}

public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null){

            slow = slow.next;
            fast = fast.next;
            if (fast != null){
                fast = fast.next;
            }
            if (fast == null){
                return false;
            }
            if (fast == slow){
                return true;
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}