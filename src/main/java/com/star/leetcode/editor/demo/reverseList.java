package star.leetcode.editor.demo;

public class reverseList {

    private ListNode reverse(ListNode head){
        if (head == null || head.next == null){
            return head;
        }

        ListNode pre = null;
        ListNode cur = head;

        while (cur != null){
            ListNode temp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = temp;
        }
        return pre;
    }

    private ListNode reverseR(ListNode head){
        if (head == null || head.next == null){
            return head;
        }

        ListNode node = reverseR(head.next);
        head.next.next = head;
        head.next = null;
        return node;
    }

    public static void main(String[] args) {

    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
    }
}
