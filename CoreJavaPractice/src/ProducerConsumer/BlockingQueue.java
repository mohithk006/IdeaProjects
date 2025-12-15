package ProducerConsumer;

// The producer consumer pattern is most essential to understanding synchronization in multithreading

// Blocking Queue can be also called bounded buffer, coz capacity is finite


import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue {
    Queue<Integer> queue;
    private final int capacity;

    public BlockingQueue(int capacity) {
        this.queue = new LinkedList<>();
        this.capacity = capacity;
    }

    public synchronized boolean add(int item) throws InterruptedException {
        while (queue.size() == capacity) {
            wait();
        }

        queue.offer(item);
        notifyAll();

        return true;
    }

    public synchronized int remove() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();   // internally this.wait()
        }

        int ele = queue.poll();
        notifyAll();   // internally this.notifyAll()

        return ele;
    }

// to define multiple threads, you override their run method
// and call the add and remove methods in them

}
