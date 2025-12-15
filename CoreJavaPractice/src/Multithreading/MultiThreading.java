package Multithreading;

class Job1 extends Thread {
    public void run() {
        for (int i = 1; i < 101; i++) {
            System.out.println("1st job executes " + i + " th task");
        }
    }
}

class Job2 extends Thread {
    public void run() {
        for (int i = 101; i < 201; i++) {
            System.out.println("2nd job executes " + i + " th task");
        }
    }
}


public class MultiThreading {
    public static void main(String[] args) {
        Job1 job1 = new Job1();
        job1.start();

        Job2 job2 = new Job2();
        job2.start();
    }
}
