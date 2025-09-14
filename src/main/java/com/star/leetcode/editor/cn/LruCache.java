package star.leetcode.editor.cn;

import java.util.HashMap;

class LruCache{
    //2025-08-12 10:20:01
    //LRU 缓存
    //编号：[146]
    
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(2);
        lruCache.put(1,1);
        lruCache.put(2,2);

        lruCache.get(1);
        lruCache.put(3,3);

        lruCache.get(2);
        lruCache.put(4,4);

        lruCache.get(1);
        lruCache.get(3);
        lruCache.get(4);

        // TO TEST
    }
    
    //leetcode submit region begin(Prohibit modification and deletion)
class LRUCache {

    private int capacity;
    private int size;
    private DoubleListNode head;
    private DoubleListNode tail;
    private HashMap<Integer, DoubleListNode> cache;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.head = new DoubleListNode();
        this.tail = new DoubleListNode();
        head.next = tail;
        tail.pre = head;
        this.cache = new HashMap<>();
    }
    
    public int get(int key) {
        DoubleListNode node = cache.get(key);
        if (node == null){
            return -1;
        }
        move2Head(node);
        return node.val;
    }

    private void move2Head(DoubleListNode node){
        removeNode(node);
        add2Head(node);
    }

    private void add2Head(DoubleListNode node){
        DoubleListNode nxt = head.next;
        head.next = node;
        node.pre = head;
        node.next = nxt;
        nxt.pre = node;
    }

    private void removeNode(DoubleListNode node){
        DoubleListNode pre = node.pre;
        pre.next = node.next;
        node.next.pre = pre;
    }

    public void put(int key, int value) {
        DoubleListNode node = cache.get(key);
        if (node != null){
            // update
            move2Head(node);
            node.val = value;
            cache.put(key, node);
        }else {
            if (size >= capacity){
                DoubleListNode last = tail.pre;
                removeNode(last);
                cache.remove(last.key);
                size--;
            }
            DoubleListNode newNode = new DoubleListNode(key, value);
            cache.put(key, newNode);
            add2Head(newNode);
            size++;
        }
    }

    private static class DoubleListNode{
        private int key;
        private int val;
        private DoubleListNode pre;
        private DoubleListNode next;

        public DoubleListNode(){

        }
        public DoubleListNode(int key, int val){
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