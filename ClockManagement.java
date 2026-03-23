import java.util.Scanner;

public class ClockManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();  // Number of test cases
        
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();  // Number of clocks
            long[] a = new long[n];
            for (int j = 0; j < n; j++) {
                a[j] = scanner.nextLong();  // Initial times of the clocks
            }
            System.out.println(canManageClocks(a) ? "YES" : "NO");
        }
        
        scanner.close();
    }

    private static boolean canManageClocks(long[] a) {
        long totalTime = 0;
        for (long time : a) {
            totalTime += time;
        }
        long minTime = Long.MAX_VALUE;
        for (long time : a) {
            if (time < minTime) {
                minTime = time;
            }
        }
        return totalTime > minTime * (a.length - 1);
    }
}
