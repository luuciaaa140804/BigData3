public class MatrixUtils {

    public static double[][] randomMatrix(int n) {
        double[][] m = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = Math.random() * 10;
        return m;
    }

    public static double[][] zeros(int n) {
        return new double[n][n];
    }
}

