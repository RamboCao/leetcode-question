package star.leetcode.old.cn;

class MergeTwoSortedLists {
    //2025-05-24 20:37:45
    //合并两个有序链表
    //编号：[21]

    public static void main(String[] args) {
        Solution solution = new MergeTwoSortedLists().new Solution();
        // TO TEST
    }

    //leetcode submit region begin(Prohibit modification and deletion)

    /**
     * Definition for singly-linked list.
     */

    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

    }

    class Solution {
        //    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
//
//        ListNode dummy = new ListNode();
//        ListNode cur = dummy;
//        while(list1 != null && list2 != null){
//            if (list1.val < list2.val) {
//                cur.next = list1;
//                cur = cur.next;
//                list1 = list1.next;
//            } else {
//                cur.next = list2;
//                cur = cur.next;
//                list2 = list2.next;
//            }
//        }
//
//        if (list1 != null) {
//            cur.next = list1;
//        }
//        if (list2 != null) {
//            cur.next = list2;
//        }
//        return dummy.next;
//    }
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            if (list1 == null) {
                return list2;
            }
            if (list2 == null) {
                return list1;
            }
            if (list1.val < list2.val) {
                list1.next = mergeTwoLists(list1.next, list2);
                return list1;
            }else {
                list2.next = mergeTwoLists(list1, list2.next);
                return list2;
            }
        }

    }
//leetcode submit region end(Prohibit modification and deletion)

}