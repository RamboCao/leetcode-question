package star.leetcode.old.cn;

import java.util.HashMap;

class LruCache{
    //2025-05-29 21:42:43
    //LRU 缓存
    //编号：[146]
    
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(2);
        lruCache.put(2,1);
        lruCache.put(1,1);
        lruCache.put(2,3);
        lruCache.put(4, 1);
        lruCache.get(1);
        lruCache.get(2);
        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
     static class LRUCache {
        private int capacity;
        private int size;
        private ListNode head;
        private ListNode tail;
        private HashMap<Integer, ListNode> cache;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.size = 0;
            this.head = new ListNode();
            this.tail = new ListNode();
            this.cache = new HashMap();
            head.next = tail;
            tail.pre = head;
        }

        public int get(int key) {
            ListNode node = cache.get(key);
            if (node == null){
                return -1;
            }
            remove(node);
            add2Head(node);
            return node.val;
        }

        public void put(int key, int value) {
            ListNode node = cache.get(key);
            if (node != null){
                node.val = value;
                cache.put(key, node);
                move2Head(node);
            }else{
                if (size >= capacity){
                    ListNode remove = tail.pre;
                    cache.remove(remove.key);
                    remove(remove);
                    size--;
                }
                ListNode add = new ListNode(key, value);
                cache.put(key, add);
                add2Head(add);
                size++;
            }


        }

        private void add2Head(ListNode node){
            ListNode temp = head.next;
            head.next = node;
            node.next = temp;
            node.pre = head;
            temp.pre = node;
        }

        private void move2Head(ListNode node){
            ListNode temp = head.next;
            head.next = node;
            node.pre = head;
            node.next = temp;
            tail.pre = node;
        }

        private void remove(ListNode node){
            ListNode preNode = node.pre;
            preNode.next = node.next;
            node.next.pre = preNode;
        }


        class ListNode {
            private int key;
            private int val;
            private ListNode pre;
            private ListNode next;

            public ListNode(){

            }

            public ListNode(int key, int val){
                this.key = key;
                this.val = val;
            }
        }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
//leetcode submit region end(Prohibit modification and deletion)

}