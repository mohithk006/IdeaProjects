package Multithreading;

public class OddEvenProblem {
    public static void main(String[] args) {
        OddEven obj = new OddEven(9);

        Runnable odd = new Runnable() {
            @Override
            public void run() {
                try {
                    obj.odd();
                } catch (InterruptedException e) {
                    e.getMessage();
                }
            }
        };

        Runnable even = new Runnable() {
            @Override
            public void run() {
                try {
                    obj.even();
                } catch (InterruptedException e) {
                    e.getMessage();
                }
            }
        };

        Thread t1 = new Thread(even);
        Thread t2 = new Thread(odd);

        t1.start();
        t2.start();
    }
}

class OddEven {
    private int n;
    private int i = 1;

    public OddEven(int n) {
        this.n = n;
    }

    public synchronized void odd() throws InterruptedException {
        while (i <= n) {
            while (i % 2 == 0) {
                wait();
            }

            if (i <= n) {
                System.out.print(i + " ");
                i++;

                notify();
            }

        }
    }

    public synchronized void even() throws InterruptedException {
        while (i <= n) {
            while (i % 2 == 1) {
                wait();
            }

            if (i <= n) {
                System.out.print(i + " ");
                i++;

                notify();
            }
        }
    }
}
