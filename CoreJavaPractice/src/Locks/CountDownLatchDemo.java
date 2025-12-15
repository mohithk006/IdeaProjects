package Locks;

import java.util.concurrent.CountDownLatch;

class Task implements Runnable {
    private CountDownLatch latch;
    private int n;

    Task(CountDownLatch latch, int n) {
        this.latch = latch;
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 1; i <= n; i++) {
            System.out.println("Task " + i + " finished");
        }

        latch.countDown();
    }
}

public class CountDownLatchDemo {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(3);

        for (int i = 0; i < 11; i++) {
            Thread t = new Thread(new Task(latch, i));
            t.start();
        }

        // Main blocks until latch count becomes 0
        latch.await();

        System.out.println("At least 3 tasks have been executed");
    }
}

