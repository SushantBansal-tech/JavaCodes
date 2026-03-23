import java.util.Scanner;

public class RestoreTerrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // Number of test cases
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String s = sc.next();
            
            long[][] a = new long[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextLong();
                }
            }

            // Calculate the row and column sums
            long[] rowSum = new long[n];
            long[] colSum = new long[m];
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    rowSum[i] += a[i][j];
                    colSum[j] += a[i][j];
                }
            }

            // Determine the common sum (all rows and columns must sum to the same value)
            long totalSum = 0;
            for (long sum : rowSum) totalSum += sum;
            long commonSum = totalSum / n;  // Assuming all rows should sum equally

            // Restore the grid by filling the path cells with missing values
            int x = 0, y = 0;
            for (char move : s.toCharArray()) {
                if (a[x][y] == 0) {  // If the cell is tampered
                    a[x][y] = commonSum - rowSum[x];  // Fill with the missing value
                    // Ensure the filled value is within the specified limits
                    if (a[x][y] < -1000000000000000L || a[x][y] > 1000000000000000L) {
                        a[x][y] = 0; // Fallback if out of bounds
                    }
                    rowSum[x] += a[x][y];
                    colSum[y] += a[x][y];
                }
                if (move == 'D') x++;
                else if (move == 'R') y++;
            }

            // Print the restored grid
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
