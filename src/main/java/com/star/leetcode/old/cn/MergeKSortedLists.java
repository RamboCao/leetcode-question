package star.leetcode.old.cn;

import java.util.List;

class MergeKSortedLists{
    //2025-05-24 21:20:47
    //合并 K 个升序链表
    //编号：[23]
    
    public static void main(String[] args) {
        Solution solution = new MergeKSortedLists().new Solution();
        // TO TEST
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
    public ListNode mergeKLists(ListNode[] lists) {
        // 两两合并最好归并
//        ListNode res = new ListNode(-100001);
//
//        for (int i = 0; i < lists.length; i++) {
//            res = merge2List(res, lists[i]);
//        }
//        return res.next;
        if (lists.length == 0){
            return null;
        }
        return mergeKListCore(lists, 0, lists.length - 1);
    }

    public ListNode mergeKListCore(ListNode[] lists, int start, int end){

        if (end - start == 1){
            return merge2List(lists[start], lists[end]);
        }
        if (end - start == 0){
            return merge2List(lists[start], null);
        }
        int mid = (start + end) / 2;
        ListNode l1 = mergeKListCore(lists, start, mid);
        ListNode l2 = mergeKListCore(lists, mid + 1, end);
        return merge2List(l1, l2);
    }

    public ListNode merge2List(ListNode l1, ListNode l2){
        if (l1 == null){
            return l2;
        }
        if (l2 == null) {
            return l1;
        }
        if (l1.val < l2.val){
            l1.next = merge2List(l1.next, l2);
            return l1;
        }else {
            l2.next = merge2List(l1, l2.next);
            return l2;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)

}