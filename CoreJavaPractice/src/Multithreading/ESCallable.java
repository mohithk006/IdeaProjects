package Multithreading;

import java.util.concurrent.*;

class Work implements Callable<Integer> {
    private final int n;
    private int sum;

    public Work(int n) {
        this.n = n;
    }

    @Override
    public Integer call() throws Exception {
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }
}

public class ESCallable {
    static void main() throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(1);

        Future<Integer> result1 = executor.submit(new Work(1));
        Future<Integer> result2 = executor.submit(new Work(4));
        Future<Integer> result3 = executor.submit(new Work(3));

//        System.out.println(STR."Result 1: \{result1.get()}");
//        System.out.println(STR."Result 2: \{result2.get()}");
//        System.out.println(STR."Result 3: \{result3.get()}");

        executor.shutdown();
    }

}
