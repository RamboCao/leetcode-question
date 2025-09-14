package star.leetcode.old.cn;

import java.util.LinkedList;
import java.util.List;

class PalindromeLinkedList{
    //2025-05-23 09:11:38
    //回文链表
    //编号：[234]
    
    public static void main(String[] args) {
        Solution solution = new PalindromeLinkedList().new Solution();
        // TO TEST
         solution.isPalindrome(ListNode.create("1, 2, 1"));
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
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
    public boolean isPalindrome(ListNode head) {
//      int[] nums = new int[100001];
//      int i = 0;
//      while (head != null){
//          nums[i] = head.val;
//          i++;
//          head = head.next;
//      }
//
//      int left = 0;
//      int right = i - 1;
//      while (left <= right) {
//          if (nums[left] != nums[right]){
//              return false;
//          }
//          left++;
//          right--;
//      }
//      return true;
        // [1, 2]
        // [1,2, 2,1]
        // [1, 2,  1]
        ListNode fast = head;
        ListNode slow = head;
        while (fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        fast = slow.next;
        slow.next = null;

        ListNode reverseFast = reverse(fast);

        while(head != null && reverseFast != null){
            if (head.val != reverseFast.val){
                return false;
            }
            head = head.next;
            reverseFast = reverseFast.next;
        }
        return true;
    }

    public ListNode reverse(ListNode head){
        if (head == null || head.next == null) {
            return head;
        }

        ListNode pre = null;
        ListNode cur = head;
        while(cur != null){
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