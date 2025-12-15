package ProducerConsumer;

class Producer extends Thread {
    private final BlockingQueue queue;

    public Producer(BlockingQueue queue) {
        this.queue = queue;
    }
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                queue.add(i);
//                System.out.println(STR."Produced: \{i}");
            }
        } catch (InterruptedException e) {
            e.getMessage();
        }
    }
}

class Consumer extends Thread {
    private BlockingQueue queue;

    public Consumer(BlockingQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                int val = queue.remove();
//                System.out.println(STR."Consumed: \{val}");
            }
        } catch (InterruptedException e) {
            e.getMessage();
        }

    }

}

public class Main {
    static void main() {
        BlockingQueue queue = new BlockingQueue(3);

        Thread producer = new Producer(queue);
        Thread consumer = new Consumer(queue);

        producer.start();
        consumer.start();
    }
}



