package Multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task extends Thread {
    private int n;

    public Task(int n) {
        this.n = n;
    }

    public void run() {
        for (int i = n; i <= n * 10; i++) {
            System.out.println("Task " + n + " executes " + i + " th sub task");
        }
    }
}


public class ExecutorServiceExample {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(6);

        executor.execute(new Task(1));
        executor.execute(new Task(2));
        executor.execute(new Task(3));
        executor.execute(new Task(4));
        executor.execute(new Task(5));
        executor.execute(new Task(6));

        executor.shutdown();
    }
}
