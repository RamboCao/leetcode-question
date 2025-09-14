package star.leetcode.editor.demo;


public class PrintOddEven {

    private int count;

    private final Object lock = new Object();

    private void print(int target){
        for (int i = 0; i < 100; i++) {
            synchronized (lock){
                try {
                    while((count % 2) != target){
                        lock.wait();
                    }
                    System.out.println(Thread.currentThread().getName() + " " + count++);
                    lock.notifyAll();
                } catch (Exception e){
                }

            }
        }

    }

    public static void main(String[] args) {
        PrintOddEven printOddEven = new PrintOddEven();
        new Thread(() -> printOddEven.print(0), "偶数线程").start();
        new Thread(() -> printOddEven.print(1), "奇数线程").start();
    }
}
