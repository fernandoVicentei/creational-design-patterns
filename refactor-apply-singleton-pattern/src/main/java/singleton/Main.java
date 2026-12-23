package singleton;

public class Main {

    public static void main(String[] args) {

        Runnable task = () -> {
            AppConfig config = AppConfig.getInstance();

            System.out.println(
                Thread.currentThread().getName()
                + " -> "
                + config.hashCode()
            );
        };

        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");
        Thread thread4 = new Thread(task, "Thread-4");

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
    }
}