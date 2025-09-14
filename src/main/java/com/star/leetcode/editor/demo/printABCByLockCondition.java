package star.leetcode.editor.demo;


import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class printABCByLockCondition {

    private int num = 0;
    private final Lock lock = new ReentrantLock();
    private final Condition lockConditionA = lock.newCondition();
    private final Condition lockConditionB = lock.newCondition();
    private final Condition lockConditionC = lock.newCondition();

    public static void main(String[] args) {
        printABCByLockCondition printABC = new printABCByLockCondition();
        new Thread(() -> printABC.print(printABC.lockConditionA, printABC.lockConditionB, 0), "A").start();
        new Thread(() -> printABC.print(printABC.lockConditionB, printABC.lockConditionC, 1), "B").start();
        new Thread(() -> printABC.print(printABC.lockConditionC, printABC.lockConditionA, 2), "C").start();
    }

    private void print(Condition current, Condition next, int targetNum){
        for (int i = 0; i < 10; i++) {
            try{
                lock.lock();
                while (num % 3 != targetNum){
                    current.await();
                }
                System.out.print(Thread.currentThread().getName());
                num++;
                next.signal();
            }catch (InterruptedException e){
                System.out.println(e.toString());
            }finally {
                lock.unlock();
            }

        }

    }

}
