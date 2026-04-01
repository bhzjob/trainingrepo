package weektwo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ThreadPractice {

    static List<Employee> employees = List.of(
            new Employee("E001", "Ravi",    "Engineering", 85000, true,  6),
            new Employee("E002", "Sneha",   "HR",           52000, true,  2),
            new Employee("E003", "Arjun",   "Engineering",  95000, false, 8),
            new Employee("E004", "Meena",   "Finance",       61000, true,  4),
            new Employee("E005", "Karthik", "Engineering",  72000, true,  3)
    );

    // Q1 — Create a Runnable that prints each employee's name and which
    //       thread it's running on. Run it on a named platform thread.
    //       Expected output: "Processing Ravi on thread: employee-worker"
    public static void q1() throws InterruptedException {

        Runnable rt = new Runnable() {
            @Override
            public void run() {
                for(Employee e : employees){
                    System.out.println("Processing "+e.getName()+" on thread: "+Thread.currentThread().getName());
                }
            }
        };

        Thread t1 = new Thread(rt);
        t1.setName("q1-thread");
        t1.start();
        t1.join();
    }

    // Q2 — Run all 5 employees through a task using a fixed thread pool
    //       of size 3. Each task prints the employee name + thread name.
    //       Shut down the pool after all tasks complete.
    public static void q2() throws InterruptedException {
        ExecutorService ex = Executors.newFixedThreadPool(3);

        for (Employee e: employees){
            ex.submit(()->
                    System.out.println("Employee Name :"+ e.getName() +
                            " TName "+ Thread.currentThread().getName()));
        }
        ex.shutdown();
        ex.awaitTermination(5, TimeUnit.SECONDS);
    }

//     Q3 — Use Callable + Future to calculate and return the
//           highest salary among all employees asynchronously.
//           Use a timeout of 3 seconds.
    public static double q3() throws Exception {

        Callable<Double> ct = new Callable<Double>() {
            @Override
            public Double call() throws Exception {
                return employees.stream()
                        .mapToDouble(Employee::getSalary)
                        .max()
                        .orElseThrow(() -> new RuntimeException("No employes"));
            }
        };

        ExecutorService service = Executors.newFixedThreadPool(3);


        Future<Double> ft = service.submit(ct);
        Double ans = ft.get(3,TimeUnit.SECONDS);
        service.shutdown();
        return ans;
    }

    // Q4 — Use virtual threads to process all 5 employees in parallel.
    //       Each task should print:
    //       "Virtual: true | Processing: <name>"
    //       Use Executors.newVirtualThreadPerTaskExecutor()
    public static void q4() throws InterruptedException {

        ExecutorService es = Executors.newVirtualThreadPerTaskExecutor();

        List<Future<?>> futures = new ArrayList<>();


        for (Employee e : employees) {
            Future<?> f = es.submit(() ->
                    System.out.println("Virtual: " + Thread.currentThread().isVirtual() + Thread.currentThread().threadId()
                            + " | Processing: " + e.getName())
            );
            futures.add(f);
        }

        // Wait for all tasks to complete
        for (Future<?> f : futures) {
            try { f.get(); } catch (Exception ex) { ex.printStackTrace(); }
        }

        es.shutdown();
    }


    public static void main(String[] args) throws Exception {
        System.out.println("--- Q1 ---"); q1();
        System.out.println("--- Q2 ---"); q2();
        System.out.println("--- Q3 ---"); System.out.println("Max salary: " + q3());
        System.out.println("--- Q4 ---"); q4();
    }
}