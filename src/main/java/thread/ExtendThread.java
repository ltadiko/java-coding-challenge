package thread;

public class ExtendThread extends Thread{
    @Override
    public void run() {
        System.out.println("Hello from thread " + this.getName());
    }

    public static void main(String[] args) {
        ExtendThread thread = new ExtendThread();
        thread.start();
    }
}
