import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListBenchmark {
    private static final int WARMUP_RUNS = 2;
    private static final int MEASURE_RUNS = 5;
    private static final int ELEMENTS_COUNT = 10_000;

    private static long benchmarkArrayListAdd() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new ArrayList<>();
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
            }
            long end = System.nanoTime();
            if (list.size() != ELEMENTS_COUNT) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkLinkedListAdd() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new LinkedList<>();
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
            }
            long end = System.nanoTime();
            if (list.size() != ELEMENTS_COUNT) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkArrayListAddFirst() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new ArrayList<>();
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(0, i);
            }
            long end = System.nanoTime();
            if (list.size() != ELEMENTS_COUNT) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkLinkedListAddFirst() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new LinkedList<>();
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(0, i);
            }
            long end = System.nanoTime();
            if (list.size() != ELEMENTS_COUNT) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkArrayListAddMiddle() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new ArrayList<>();
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                int middle = list.size() / 2;
                list.add(middle, i);
            }
            long end = System.nanoTime();
            if (list.size() != ELEMENTS_COUNT) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkLinkedListAddMiddle() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new LinkedList<>();
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                int middle = list.size() / 2;
                list.add(middle, i);
            }
            long end = System.nanoTime();
            if (list.size() != ELEMENTS_COUNT) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkArrayListGet() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new ArrayList<>();
            long sum1 = 0;
            long sum2 = 0;
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
                sum1 += i;
            }
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                sum2 += list.get(i);
            }
            long end = System.nanoTime();
            if (sum1 != sum2) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkLinkedListGet() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new LinkedList<>();
            long sum1 = 0;
            long sum2 = 0;
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
                sum1 += i;
            }
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                sum2 += list.get(i);
            }
            long end = System.nanoTime();
            if (sum1 != sum2) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkArrayListRemoveFirst() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
            }
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.remove(0);
            }
            long end = System.nanoTime();
            if (!list.isEmpty()) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkLinkedListRemoveFirst() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new LinkedList<>();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
            }
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.remove(0);
            }
            long end = System.nanoTime();
            if (!list.isEmpty()) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkArrayListRemoveLast() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
            }
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.remove(list.size() - 1);
            }
            long end = System.nanoTime();
            if (!list.isEmpty()) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    private static long benchmarkLinkedListRemoveLast() {
        long totalTime = 0;
        for (int run = 0; run < WARMUP_RUNS + MEASURE_RUNS; run++) {
            List<Integer> list = new LinkedList<>();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.add(i);
            }
            long start = System.nanoTime();
            for (int i = 0; i < ELEMENTS_COUNT; i++) {
                list.remove(list.size() - 1);
            }
            long end = System.nanoTime();
            if (!list.isEmpty()) {
                throw new IllegalStateException();
            }
            if (run >= WARMUP_RUNS) {
                totalTime += end - start;
            }
        }
        return totalTime / MEASURE_RUNS;
    }

    public static void main(String[] args) {
        System.out.println("ArrayList add: " + benchmarkArrayListAdd() + " ns");
        System.out.println("LinkedList add: " + benchmarkLinkedListAdd() + " ns");
        System.out.println("ArrayList addFirst: " + benchmarkArrayListAddFirst() + " ns");
        System.out.println("LinkedList addFirst: " + benchmarkLinkedListAddFirst() + " ns");
        System.out.println("ArrayList addMiddle: " + benchmarkArrayListAddMiddle() + " ns");
        System.out.println("LinkedList addMiddle: " + benchmarkLinkedListAddMiddle() + " ns");
        System.out.println("ArrayList get: " + benchmarkArrayListGet() + " ns");
        System.out.println("LinkedList get: " + benchmarkLinkedListGet() + " ns");
        System.out.println("ArrayList removeFirst: " + benchmarkArrayListRemoveFirst() + " ns");
        System.out.println("LinkedList removeFirst: " + benchmarkLinkedListRemoveFirst() + " ns");
        System.out.println("ArrayList removeLast: " + benchmarkArrayListRemoveLast() + " ns");
        System.out.println("LinkedList removeLast: " + benchmarkLinkedListRemoveLast() + " ns");
    }
}
