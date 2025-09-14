package star.leetcode.old.cn;

class ReverseLinkedListIi{
    //2025-06-12 17:22:26
    //反转链表 II
    //编号：[92]
    
    public static void main(String[] args) {
        Solution solution = new ReverseLinkedListIi().new Solution();
        // TO TEST
        //输入：head = [1,2,3,4,5], left = 2, right = 4 输出：[1,4,3,2,5]
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 */

public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode p0 = dummy;
        for (int i = 0; i < left-1; i++) {
            p0 = p0.next;
        }

        ListNode pre = null;
        ListNode cur = p0.next;
        for (int i = 0; i < right - left + 1; i++) {
            ListNode temp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = temp;
        }

        p0.next.next = cur;
        p0.next = pre;
        return dummy.next;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}