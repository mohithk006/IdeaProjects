package Multithreading;

class T1 implements Runnable {
    private final String lock1;
    private final String lock2;

    public T1(String lock1, String lock2) {
        this.lock1 = lock1;
        this.lock2 = lock2;
    }

    @Override
    public void run() {
        synchronized(lock1) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized(lock2) {
                System.out.println("T1 started");
            }
        }
    }
}

class T2 implements Runnable {
    private final String lock1;
    private final String lock2;

    public T2(String lock1, String lock2) {
        this.lock1 = lock1;
        this.lock2 = lock2;
    }

    @Override
    public void run() {
        synchronized(lock2) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized(lock1) {
                System.out.println("T2 started");
            }
        }
    }
}


public class Deadlock {
    public static void main(String[] args) {
        String lock1 = "abc";
        String lock2 = "xyz";

        System.out.println("main started");

        Thread thread1 = new Thread(new T1(lock1, lock2));
        Thread thread2 = new Thread(new T2(lock1, lock2));

        thread1.start();
        thread2.start();

        System.out.println("Main Ended");
    }
}
