public class TreeConstruction {
    public void constructTree(double[] p, double[] q) {
        int n = q.length;
        double[][] e = new double[n + 2][n + 1];
        double[][] w = new double[n + 2][n + 1];
        int[][] root = new int[n + 1][n + 1];

        // Initialization
        for (int i = 1; i <= n + 1; i++) {
            e[i][i - 1] = q[i - 1];
            w[i][i - 1] = q[i - 1];
        }

        // Nested loop
        for (int l = 1; l <= n; l++) {
            for (int i = 1; i <= n - l + 1; i++) {
                int j = i + l - 1;
                e[i][j] = Double.MAX_VALUE;
                w[i][j] = w[i][j - 1] + p[j] + q[j];
                for (int r = i; r <= j; r++) {
                    double t = e[i][r - 1] + e[r + 1][j] + w[i][j];
                    if (t < e[i][j]) {
                        e[i][j] = t;
                        root[i][j] = r;
                    }
                }
            }
        }

        // Print e matrix
        System.out.println("e matrix:");
        for (int i = 1; i <= n + 1; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.print(e[i][j] + " ");
            }
            System.out.println();
        }

        // Print root matrix
        System.out.println("\nroot matrix:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(root[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        TreeConstruction treeConstruction = new TreeConstruction();
        double[] p = {0, 0.04, 0.06, 0.08, 0.02, 0.10, 0.12, 0.14};
        double[] q = {0.06, 0.06, 0.06, 0.06, 0.05, 0.05, 0.05, 0.05};
        treeConstruction.constructTree(p, q);
    }
}
