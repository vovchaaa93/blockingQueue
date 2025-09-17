import java.util.LinkedList;

public class BlockingQueue<T> {
    private final LinkedList<T> queue;
    private final int maxSize;

    public BlockingQueue(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Очередь не может быть меньше 0");
        }
        this.queue = new LinkedList<>();
        this.maxSize = maxSize;
    }

    public synchronized void enqueue (T element) throws InterruptedException {
        while (queue.size() == maxSize) {
            wait();
        }
        queue.add(element);
        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        T element = queue.removeFirst();
        notifyAll();
        return element;
    }

    public synchronized int size() {
        return queue.size();
    }

}
