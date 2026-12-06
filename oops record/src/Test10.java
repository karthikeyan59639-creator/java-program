

import java.util.concurrent.atomic.AtomicBoolean;

public class Test10 {
    public static void main(String[] args) {

        System.out.println("Name: Karthikeyan");
        System.out.println("Register No: 2117250020186");
        System.out.println("----------------------------");

        AtomicBoolean winner = new AtomicBoolean(false);

        Runnable task = () -> {

            String name = Thread.currentThread().getName();

            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println(name + " - Step " + i);
                    Thread.sleep(500);
                }

                System.out.println(name + " Finished!");

                if (winner.compareAndSet(false, true)) {
                    System.out.println(name + " Wins the Race!");
                }

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread a = new Thread(task, "Runner A");
        Thread b = new Thread(task, "Runner B");

        a.start();
        b.start();

        try {
            a.join();
            b.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Winner Flag Validation Completed!");
    }
}