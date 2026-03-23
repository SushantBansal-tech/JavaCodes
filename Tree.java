import java.util.*;

public class Tree {

    static final long INF = (long) 1e9;
    static final long[] dx = {0, 0, 1, -1};
    static final long[] dy = {1, -1, 0, 0};

    static boolean isSafe(long x, long y, long n, long m) {
        return x >= 0 && x < n && y >= 0 && y < m;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();
            long cost = sc.nextLong();

            long[][] v = new long[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    v[i][j] = sc.nextLong();
                }
            }

            long gx = 0, gy = 0, ax = 0, ay = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (v[i][j] == 2) {
                        gx = i;
                        gy = j;
                    }
                    if (v[i][j] == 4) {
                        ax = i;
                        ay = j;
                    }
                }
            }

            // dist[x][y][goods]
            long[][][] dist = new long[n][m][2001];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    Arrays.fill(dist[i][j], INF);
                }
            }

            dist[(int) gx][(int) gy][0] = 0;

            // priority queue: {distance, x, y, goods}
            PriorityQueue<long[]> pq = new PriorityQueue<>(
                    Comparator.comparingLong(a -> a[0])
            );
            pq.add(new long[]{0, gx, gy, 0});

            while (!pq.isEmpty()) {
                long[] z = pq.poll();
                long dis = z[0];
                int x = (int) z[1];
                int y = (int) z[2];
                int goods = (int) z[3];

                if (dist[x][y][goods] < dis) continue;

                // normal cell / garage / airport
                if (v[x][y] == 0 || v[x][y] == 2 || v[x][y] == 4) {
                    for (int i = 0; i < 4; i++) {
                        int nx = (int) (x + dx[i]);
                        int ny = (int) (y + dy[i]);

                        if (isSafe(nx, ny, n, m) && v[nx][ny] != 1) {
                            long newCost = dis + goods + 1;
                            if (newCost <= cost && dist[nx][ny][goods] > newCost) {
                                dist[nx][ny][goods] = newCost;
                                pq.add(new long[]{newCost, nx, ny, goods});
                            }
                        }
                    }
                }
                // warehouse cell
                else if (v[x][y] == 3) {
                    for (int i = 0; i < 4; i++) {
                        int nx = (int) (x + dx[i]);
                        int ny = (int) (y + dy[i]);

                        if (isSafe(nx, ny, n, m) && v[nx][ny] != 1) {
                            for (int j = goods; j <= 2000; j++) {
                                long newCost = dis + j + 1;
                                if (newCost <= cost && dist[nx][ny][j] > newCost) {
                                    dist[nx][ny][j] = newCost;
                                    pq.add(new long[]{newCost, nx, ny, j});
                                }
                            }
                        }
                    }
                }
            }

            long res = 0;
            for (int i = 0; i <= 2000; i++) {
                if (dist[(int) ax][(int) ay][i] <= cost) {
                    res = i;
                }
            }

            System.out.println(res);
        }
        sc.close();
    }
}
