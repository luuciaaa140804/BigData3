import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MatrixParallelExecutor {

    public static double[][] multiply(double[][] A, double[][] B, int numThreads) throws InterruptedException {
        int n = A.length;
        double[][] C = new double[n][n];

        ExecutorService pool = Executors.newFixedThreadPool(numThreads);

        for (int i = 0; i < n; i++) {
            int row = i;
            pool.submit(() -> {
                for (int j = 0; j < n; j++) {
                    double sum = 0;
                    for (int k = 0; k < n; k++) {
                        sum += A[row][k] * B[k][j];
                    }
                    C[row][j] = sum;
                }
            });
        }

        pool.shutdown();
        while (!pool.isTerminated()) {}

        return C;
    }
}
