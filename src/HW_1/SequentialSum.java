package HW_1;
// Тест

public class SequentialSum {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        long sum = 0;
        for (int i = 1; i <= 1_000_000; i++) {
            sum += i;
        }

        long end = System.currentTimeMillis();

        System.out.println("Sequential sum = " + sum);
        System.out.println("Time taken (ms): " + (end - start));
    }
}

