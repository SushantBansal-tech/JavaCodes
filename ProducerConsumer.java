import java.util.concurrent.Semaphore;
import java.util.LinkedList;
import java.util.Queue;

class ProducerConsumer {
    private static final int BUFFER_SIZE = 5;
    private static final Semaphore mutex = new Semaphore(1);
    private static final Semaphore items = new Semaphore(0);
    private static final Semaphore spaces = new Semaphore(BUFFER_SIZE);
    private static final Queue<Integer> buffer = new LinkedList<>();

    static class Producer implements Runnable {
        @Override
        public void run() {
            try {
                int item = 0;
                while (true) {
                    item++;
                    spaces.acquire(); 
                    mutex.acquire();  

        
                    buffer.add(item);
                    System.out.println("Produced: " + item);

                    mutex.release(); 
                    items.release(); 

                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class Consumer implements Runnable {
        @Override
        public void run() {
            try {
                while (true) {
                    items.acquire();
                    mutex.acquire(); 

                    
                    int item = buffer.poll();
                    System.out.println("Consumed: " + item);

                    mutex.release(); 
                    spaces.release(); 

                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Thread producer1 = new Thread(new Producer(), "Producer 1");
        Thread producer2 = new Thread(new Producer(), "Producer 2");
        Thread consumer1 = new Thread(new Consumer(), "Consumer 1");
        Thread consumer2 = new Thread(new Consumer(), "Consumer 2");

        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();
    }
}
