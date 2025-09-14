package star.leetcode.editor.demo;

public class Reverse {

    public int reverse(int x) {
        return (int) (x > 0 ? reverseCore(x) : -1 * reverseCore(-x));
    }

    public long reverseCore(int x){
        long result = 0;

        while (x > 0) {
            if (x > 10){
                result = result * 10 + x % 10;
            }else {
                result = result * 10 + x;
            }
            if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE){
                return 0;
            }
            x = x / 10;
        }

        return result;

    }

    public static void main(String[] args) {
        Reverse reverse = new Reverse();
        reverse.reverse(0);
    }

}
