package Threads;

import java.util.concurrent.Executors;

public class VirtualThread {
    public static void main(String[] args) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100000; i++) {
                executor.submit( () -> System.out.println("Hello from " + Thread.currentThread()));
            }
        }
    }

}
