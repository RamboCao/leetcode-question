package star.leetcode.old.cn;

class IntersectionOfTwoLinkedLists{
    //2025-05-31 17:57:03
    //相交链表
    //编号：[160]
    
    public static void main(String[] args) {
        Solution solution = new IntersectionOfTwoLinkedLists().new Solution();
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for singly-linked list.
 */

public class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null){
            return null;
        }
        int lenA = 0;
        int lenB = 0;
        ListNode tempA = headA;
        ListNode tempB = headB;
        while (tempA != null){
            lenA++;
            tempA = tempA.next;
        }
        while (tempB != null){
            lenB++;
            tempB = tempB.next;
        }

        if (lenB > lenA){
            ListNode temp = headA;
            headA = headB;
            headB = temp;
        }
        int diff = Math.abs(lenA - lenB);
        // lenA >= lenB
        while (diff > 0){
            headA = headA.next;
            diff--;
        }

        while (headA != null && headB != null){
            if (headA == headB){
                return headA;
            }
            headA = headA.next;
            headB = headB.next;
        }

        return headA;

    }
}
//leetcode submit region end(Prohibit modification and deletion)

}