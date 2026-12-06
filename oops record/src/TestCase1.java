

import java.rmi.Naming;
import java.rmi.Remote;
import java.util.concurrent.*;

public class TestCase1 {

    public static void main(String[] args) {

        System.out.println("Name: A. Karthikeyan");
        System.out.println("Register No: 2117250020186");
        System.out.println("TEST CASE 1: NORMAL TEST");

        ExecutorService pool =
                Executors.newFixedThreadPool(5);

        try {
            Remote server = (Remote)
                    Naming.lookup("rmi://localhost:1099/TaskServer");

            long start = System.currentTimeMillis();

            Future<?>[] tasks = new Future[5];

            for (int i = 0; i < 5; i++) {
                final int n = i + 1;

                tasks[i] = pool.submit(() -> {
                    try {
                        System.out.println(
                            ( (Object) server).processTask("Client-" + n, 2000));
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                });
            }

            for (Future<?> task : tasks)
                task.get();

            System.out.println("Total Time: " +
                    (System.currentTimeMillis() - start) + " ms");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        pool.shutdown();
    }
}