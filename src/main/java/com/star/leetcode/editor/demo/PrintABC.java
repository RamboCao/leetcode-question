package star.leetcode.editor.demo;


public class PrintABC {


    private static final Object lock = new Object();

    private static int num = 0;

    public void print(int targetNum) {
        for (int i = 0; i < 10; i++) {
            synchronized (lock){
                try {
                    while(num % 3 != targetNum){
                        lock.wait();
                    }
                    num++;
                    System.out.print(Thread.currentThread().getName());
                    lock.notifyAll();
                }catch (InterruptedException e){
                    System.out.println(e.toString());
                }
            }
        }

    }

    public static void main(String[] args) {
        PrintABC printABC = new PrintABC();
        new Thread(() -> {
            printABC.print(0);
        }, "A").start();

        new Thread(() -> {
            printABC.print(1);
        }, "B").start();

        new Thread(() -> {
            printABC.print(2);
        }, "C").start();
    }

}
