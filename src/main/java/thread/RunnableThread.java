package thread;

public class RunnableThread {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new java.lang.Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from thread " + Thread.currentThread().getName());
                throw new RuntimeException();
            }
        }
        );
        t1.setName("Runnable Thread");
        t1.start();
        t1.sleep(10000);
        t1.setUncaughtExceptionHandler((thread, ex ) -> System.out.println("Exception in thread " + Thread.currentThread().getName()));
    }
}
