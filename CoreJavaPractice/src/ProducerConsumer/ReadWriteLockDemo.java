package ProducerConsumer;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockDemo {
    private int data = 0;

    private ReentrantReadWriteLock lock
            = new ReentrantReadWriteLock();

    public void write(int value) {

        lock.writeLock().lock();

        try {
            // shared resource -> critical section
            data = value;
        } finally {
            lock.writeLock().unlock();
        }

    }

    public int read() {
        lock.readLock().lock();
        try {
            return data;
        } finally {
            lock.readLock().unlock();
        }
    }
}
