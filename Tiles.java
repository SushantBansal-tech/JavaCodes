import java.util.*;

public class Tiles
 {

    static class Point {
        int x, y;
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static int N, K;
    static Point[] points;

    static boolean can(int mid) {
        int left = 0;
        int[] freq = new int[501]; // y range: 0..500
        int total = 0;

        for (int right = 0; right < N; right++) {
            freq[points[right].y]++;
            total++;

            while (points[right].x - points[left].x > mid) {
                freq[points[left].y]--;
                total--;
                left++;
            }

            // sliding window on y
            int sum = 0;
            int yl = 0;

            for (int yr = 0; yr <= 500; yr++) {
                sum += freq[yr];

                while (yr - yl > mid) {
                    sum -= freq[yl];
                    yl++;
                }

                if (sum >= K) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        N = sc.nextInt();
        K = sc.nextInt();

        points = new Point[N];
        for (int i = 0; i < N; i++) {
            points[i] = new Point(sc.nextInt(), sc.nextInt());
        }

        Arrays.sort(points, Comparator.comparingInt(p -> p.x));

        int lo = 0, hi = 500, ans = 500;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (can(mid)) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        System.out.println(ans);
        sc.close();
    }
}

