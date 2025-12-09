public class MainTest {

    public static void main(String[] args) throws Exception {
        int n = 800;             // matrix size
        int threads = 8;         // number of threads for executor

        double[][] A = MatrixUtils.randomMatrix(n);
        double[][] B = MatrixUtils.randomMatrix(n);

        System.out.println("Testing matrix multiplication of size " + n + "x" + n);
        System.out.println("-----------------------------------------------------");

        // SEQUENTIAL
        long tSequential = Timer.measure(() -> MatrixSequential.multiply(A, B));
        System.out.println("Sequential Time: " + tSequential + " ms");

        // PARALLEL EXECUTOR
        long tExecutor = Timer.measure(() -> {
            try {
                MatrixParallelExecutor.multiply(A, B, threads);
            } catch (Exception e) { e.printStackTrace(); }
        });
        System.out.println("Parallel Executor Time (" + threads + " threads): " + tExecutor + " ms");

        // PARALLEL STREAMS
        long tStreams = Timer.measure(() -> MatrixParallelStreams.multiply(A, B));
        System.out.println("Parallel Streams Time: " + tStreams + " ms");

        // SPEEDUPS
        double speedupExecutor = (double)tSequential / tExecutor;
        double speedupStreams  = (double)tSequential / tStreams;

        System.out.println("\nSPEEDUP Executor: " + speedupExecutor);
        System.out.println("SPEEDUP Streams : " + speedupStreams);

        System.out.println("END OF TESTS");
    }
}
