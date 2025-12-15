package Multithreading;

class Task1 implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i < 11; i++) {
            System.out.println("task 1 executes " + i + " th sub task");
        }
    }
}

class Task2 implements Runnable {

    @Override
    public void run() {
        for (int i = 11; i < 21; i++) {
            System.out.println("task 2 executes " + i + " th sub task");
        }
    }
}


public class ExtendRunnable {
    public static void main(String[] args) throws InterruptedException {
        Task1 task1 = new Task1();
        Thread tA = new Thread(task1);
        tA.start();
        // tB bro, let me finish first, chill
        // tB.join();

        Thread.yield();

        Task2 task2 = new Task2();
        Thread tB = new Thread(task2);
        tB.start();
    }
}
