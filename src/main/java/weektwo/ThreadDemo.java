package weektwo;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

//Thread is a
public class ThreadDemo {
    public static void main() throws InterruptedException {
        //main is also a thread
        System.out.println(Thread.currentThread().getName());

        //Ways to create a thread
        // Thread class or Runnable interface

        Runnable r = () -> System.out.println("Runnable Thread");
        Thread t = new Thread(r);
        t.start();

        //Creating a thousands of thread

        Thread arrofThread[] = new Thread[10_000];
        long start = System.currentTimeMillis();
        System.out.println(start);
        for (int i = 0; i < 10_000; i++) {
            int finalI = i;
            arrofThread[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println("In thread "+ finalI);
                }
            });
            arrofThread[i].start();
        }

        for (int i = 0; i < 10_000; i++) {
            arrofThread[i].join();
        }
        long end = System.currentTimeMillis();

        System.out.println("Time Taken " + (end-start));


        System.out.println("Executor Service :");
        // Used to create a set of thread in a pool to be reused
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        executorService.submit(()-> System.out.println("In executor service "));

        for (int i = 0; i < 100; i++) {
            int threadId=i;
            executorService.submit(()-> {
                System.out.println("Reusing same thread pool "+ threadId );
            });
        }

        executorService.shutdown();


        //Java 21+ Virtual Thread, faster than platform threads JVM maintains it

        int numOfTasks = 10_000;

        List<Thread> threads = new ArrayList<>();

        long startV = System.currentTimeMillis();

        for (int i = 0; i < numOfTasks; i++) {
            int taskId = i;
            Thread vt = Thread.startVirtualThread(() -> {
                try{
                    Thread.sleep(100);
                    System.out.println("Task "+taskId);
                }
                catch (InterruptedException e){
                    System.out.println(e.getMessage());
                }
            });
            threads.add(vt);
        }

        for(Thread ts : threads){
            ts.join();
        }
        long endV = System.currentTimeMillis();

        System.out.println("Time taken VT "+ (endV-startV) + " ms  | Time taken PT "+ (end-start) +" ms");

    }
}
