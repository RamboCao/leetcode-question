package star.leetcode.old.cn;

class ReorderList{
    //2025-05-31 15:01:54
    //重排链表
    //编号：[143]
    
    public static void main(String[] args) {
        Solution solution = new ReorderList().new Solution();
        // TO TEST
        ListNode head = ListNode.create("1,2,3,4,5,6,7");
        solution.reorderList(head);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.

 */

@SuppressWarnings("all")
public static class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    public static ListNode create(String input) {
        input = input.replaceAll("[\\[\\] ]", "");
        if (input.isEmpty()) {
            return null;
        }

        String[] parts = input.split(",");
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (String part : parts) {
            cur.next = new ListNode(Integer.parseInt(part));
            cur = cur.next;
        }
        return dummy.next;
    }
}
class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null){
            return;
        }
        ListNode mid = split(head);
        ListNode node = mid.next;
        mid.next = null;

        ListNode reverse = reverse1(node);
        merge(head, reverse);

    }

    private void merge(ListNode l1, ListNode l2) {

        while (l1 != null && l2 != null){
            ListNode headNext = l1.next;
            ListNode nodeNext = l2.next;
            l1.next = l2;
            l1 = headNext;
            l2.next = l1;
            l2 = nodeNext;

        }

    }

    public ListNode split(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode reverse(ListNode head){
        if (head == null || head.next == null){
            return head;
        }
        ListNode node = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return node;
    }

    public ListNode reverse1(ListNode head){
        if (head == null || head.next == null){
            return head;
        }
        ListNode cur = head;
        ListNode pre = null;
        while (cur != null){
            ListNode temp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = temp;
        }
        return pre;
    }


}
//leetcode submit region end(Prohibit modification and deletion)

}