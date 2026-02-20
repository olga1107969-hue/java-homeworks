package HW_1;

public class ParallelSum {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();

        Thread t1 = new Thread(() -> {
            long sum1 = 0;
            for (int i = 1; i <= 500_000; i++) {
                sum1 += i;
            }
            ResultHolder.sum1 = sum1;
        });

        Thread t2 = new Thread(() -> {
            long sum2 = 0;
            for (int i = 500_001; i <= 1_000_000; i++) {
                sum2 += i;
            }
            ResultHolder.sum2 = sum2;
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        long totalSum = ResultHolder.sum1 + ResultHolder.sum2;

        long end = System.currentTimeMillis();

        System.out.println("Parallel sum = " + totalSum);
        System.out.println("Time taken (ms): " + (end - start));
    }
}

class ResultHolder {
    static long sum1;
    static long sum2;
}


