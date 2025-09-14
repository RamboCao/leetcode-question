package star.leetcode.old.cn;

class RemoveNthNodeFromEndOfList{
    //2025-05-24 19:14:55
    //删除链表的倒数第 N 个结点
    //编号：[19]
    
    public static void main(String[] args) {
        Solution solution = new RemoveNthNodeFromEndOfList().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 */

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        for(int i = 0; i < n; i++){
            fast = fast.next;
        }
        ListNode slow = dummy;
        ListNode pre = null;

        while (fast != null) {
            pre = slow;
            slow = slow.next;
            fast = fast.next;
        }

        pre.next = slow.next;


        return dummy.next;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}