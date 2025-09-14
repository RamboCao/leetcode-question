package star.leetcode.old.cn;

class InsertionSortList{
    //2025-05-31 14:46:10
    //对链表进行插入排序
    //编号：[147]
    
    public static void main(String[] args) {
        Solution solution = new InsertionSortList().new Solution();
        // TO TEST
        ListNode head = ListNode.create("4,2,1,3");
        solution.insertionSortList(head);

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
    public ListNode insertionSortList(ListNode head) {
        ListNode cur = head;
        ListNode dummy = new ListNode(-1);
        while (cur != null){
            ListNode next = cur.next;
            if (dummy.next == null){
                dummy.next = cur;
                cur.next = null;
            }else if (cur.val <= dummy.next.val){
                ListNode temp = dummy.next;
                dummy.next = cur;
                cur.next = temp;
            }else {
                ListNode pre = null;
                ListNode node = dummy.next;

                while (node != null){
                    if (node.val > cur.val){
                        break;
                    }
                    pre = node;
                    node = node.next;
                }
                pre.next = cur;
                cur.next = node;
            }
            cur = next;
        }
        return dummy.next;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}