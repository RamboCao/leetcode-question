package star.leetcode.old.cn;

class AddTwoNumbers{
    //2025-05-22 16:42:34
    //两数相加
    //编号：[2]
    
    public static void main(String[] args) {
        Solution solution = new AddTwoNumbers().new Solution();
        ListNode l1 = ListNode.create("2,4,9");
        ListNode l2 = ListNode.create("5,6,4,9");
        ListNode listNode = solution.addTwoNumbers(l1, l2);
        ListNode.printList(listNode);
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 *
 */
static class ListNode {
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        int value = 0;
        int cin = 0;
        while(l1 != null && l2 != null) {
            int sum =  l1.val + l2.val + cin;
             value = sum % 10;
             cin = sum >= 10 ? 1 : 0;
            ListNode node = new ListNode(value);
            cur.next = node;
            cur = node;
            l1 = l1.next;
            l2 = l2.next;
        }

        if (l1 == null){
            l1 = l2;
        }
        while (l1 != null){
            int sum =  l1.val + cin;
            value = sum % 10;
            cin = sum >= 10 ? 1 : 0;
            ListNode node = new ListNode(value);
            cur.next = node;
            cur = node;
            l1 = l1.next;
        }
        if (cin == 1){
            ListNode node = new ListNode(1);
            cur.next = node;
        }
        return dummy.next;
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}