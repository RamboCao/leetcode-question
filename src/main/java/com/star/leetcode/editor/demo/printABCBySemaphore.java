package star.leetcode.editor.demo;


import java.util.concurrent.Semaphore;

public class printABCBySemaphore {

    private Semaphore semaphoreA = new Semaphore(1);
    private Semaphore semaphoreB = new Semaphore(0);
    private Semaphore semaphoreC = new Semaphore(0);

    public static void main(String[] args) {
        printABCBySemaphore printABC = new printABCBySemaphore();
        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try{
                    printABC.semaphoreA.acquire();
                    System.out.print(Thread.currentThread().getName());
                    printABC.semaphoreB.release();
                }catch (Exception e){
                    System.out.println(e.toString());
                }
            }
        }, "A").start();

        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try{
                    printABC.semaphoreB.acquire();
                    System.out.print(Thread.currentThread().getName());
                    printABC.semaphoreC.release();
                }catch (Exception e){
                    System.out.println(e.toString());
                }
            }
        }, "B").start();

        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try{
                    printABC.semaphoreC.acquire();
                    System.out.print(Thread.currentThread().getName());
                    printABC.semaphoreA.release();
                }catch (Exception e){
                    System.out.println(e.toString());
                }
            }
        }, "C").start();
    }

}
