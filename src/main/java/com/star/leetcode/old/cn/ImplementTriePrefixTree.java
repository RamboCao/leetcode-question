package star.leetcode.old.cn;

class ImplementTriePrefixTree{
    //2025-06-01 22:11:53
    //实现 Trie (前缀树)
    //编号：[208]

    public static void main(String[] args) {

        // TO TEST
    }

    //leetcode submit region begin(Prohibit modification and deletion)
class Trie {

    private static class Node{
        private Node[] children = new Node[26];
        private boolean end;
    }

    private final Node root = new Node();

    public Trie() {

    }

    public void insert(String word) {
        Node cur = root;
        for (char c : word.toCharArray()){
            c -=  'a';
            if (cur.children[c] == null){
                cur.children[c] = new Node();
            }
            cur = cur.children[c];
        }
        cur.end = true;
    }

    public boolean search(String word) {
        return find(word) == 2;
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != 0;
    }

    private int find(String word){
        Node cur = root;
        for(char c : word.toCharArray()){
            c -= 'a';
            if (cur.children[c] == null){
                return 0;
            }
            cur = cur.children[c];
        }
        // 2 匹配 1 前缀
        return cur.end ? 2:1;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
//leetcode submit region end(Prohibit modification and deletion)

}