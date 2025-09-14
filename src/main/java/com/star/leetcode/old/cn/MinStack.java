//package star.leetcode.old.cn;
//
//import java.util.Stack;
//
//class MinStack{
//    //2025-05-31 21:04:02
//    //最小栈
//    //编号：[155]
//
//    public static void main(String[] args) {
//        Solution solution = new MinStack().new Solution();
//        // TO TEST
//    }
//
//    //leetcode submit region begin(Prohibit modification and deletion)
//class MinStack {
//
//    private Stack<Integer> stack;
//    private Stack<Integer> minStack;
//
//    public MinStack() {
//        this.stack = new Stack<>();
//        this.minStack = new Stack<>();
//    }
//
//    public void push(int val) {
//        stack.push(val);
//        if (minStack.isEmpty()){
//            minStack.push(val);
//        }else {
//            int min = minStack.peek();
//            minStack.push(Math.min(val, min));
//        }
//    }
//
//    public void pop() {
//        stack.pop();
//        minStack.pop();
//    }
//
//    public int top() {
//        return stack.peek();
//    }
//
//    public int getMin() {
//        return minStack.peek();
//    }
//}
//
///**
// * Your MinStack object will be instantiated and called as such:
// * MinStack obj = new MinStack();
// * obj.push(val);
// * obj.pop();
// * int param_3 = obj.top();
// * int param_4 = obj.getMin();
// */
////leetcode submit region end(Prohibit modification and deletion)
//
//}