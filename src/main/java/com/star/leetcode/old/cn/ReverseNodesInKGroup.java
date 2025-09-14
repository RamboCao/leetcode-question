package star.leetcode.old.cn;

class ReverseNodesInKGroup{
    //2025-06-12 20:59:36
    //K 个一组翻转链表
    //编号：[25]
    
    public static void main(String[] args) {
        Solution solution = new ReverseNodesInKGroup().new Solution();
        // TO TEST
        ListNode head = ListNode.create("1,2,3,4,5");
        ListNode res = solution.reverseKGroup(head, 2);
        ListNode.printList(res);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 */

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

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(" -> ");
            }
            head = head.next;
        }
        System.out.println();
    }
}
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        int n = 0;
        ListNode cur = dummy.next;
        while(cur != null){
            n++;
            cur = cur.next;
        }
        cur = head;
        while (n >= k){
            
        }
        return null;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}