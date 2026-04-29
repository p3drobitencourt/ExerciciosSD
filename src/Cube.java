import java.util.concurrent.Semaphore;

public class Cube {
    private int content;
    public static final int LOOPS = 10;

    private final Semaphore empty = new Semaphore(1);
    private final Semaphore full = new Semaphore(0);

    public int get(String consumer) {
        try {
            full.acquire();
            System.out.printf("\nConsumidor %s consumiu %d", consumer, content);
            empty.release();
        } catch (InterruptedException e) {}
        return content;
    }

    public void set(String producer, int value) {
        try {
            empty.acquire();
            content = value;
            System.err.printf("\nProdutor %s produziu %d", producer, content);
            full.release();
        } catch (InterruptedException e) {}
    }
}