package Stream_API;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StreamEx {
    public static void main(String a[]) {

        int size = 1000;

        List<Integer> nums = new ArrayList<>(size);
        Random ran = new Random();

        for (int i = 1; i <= size; i++) {
            nums.add(ran.nextInt(100));
        }

        // Warm-up
        nums.stream().mapToInt(n -> n * 2).sum();
        nums.parallelStream().mapToInt(n -> n * 2).sum();

        // Sequential
        long startSeq = System.nanoTime();

        int sum1 = nums.stream()
                .mapToInt(n -> {
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    return n * 2;
                })
                .sum();

        long endSeq = System.nanoTime();

        // Parallel
        long startPara = System.nanoTime();

        int sum2 = nums.parallelStream()
                .mapToInt(n -> {
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    return n * 2;
                })
                .sum();

        long endPara = System.nanoTime();

        System.out.println("Same result: " + (sum1 == sum2));

        System.out.println("Sequential: "
                + (endSeq - startSeq) / 1_000_000 + " ms");

        System.out.println("Parallel: "
                + (endPara - startPara) / 1_000_000 + " ms");
    }
}

