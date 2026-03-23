import java.util.*;

public class apples_1{

    static class State {
        int x, y, dir, apples;
        State(int x, int y, int dir, int apples) {
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.apples = apples;
        }
    }

    static final int INF = Integer.MAX_VALUE;

    // Directions: Right, Down, Left, Up
    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int tc = 1; tc <= t; tc++) {
            int n = sc.nextInt();
            int[][] grid = new int[n][n];

            int totalApples = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    grid[i][j] = sc.nextInt();
                    totalApples = Math.max(totalApples, grid[i][j]);
                }
            }

            int[][][][] dp = new int[n][n][totalApples + 1][4];
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    for (int a = 0; a <= totalApples; a++)
                        Arrays.fill(dp[i][j][a], INF);

            Deque<State> dq = new ArrayDeque<>();

            int startApples = (grid[0][0] == 1) ? 1 : 0;
            dp[0][0][startApples][0] = 0;
            dq.addFirst(new State(0, 0, 0, startApples));

            while (!dq.isEmpty()) {
                State cur = dq.pollFirst();
                int curCost = dp[cur.x][cur.y][cur.apples][cur.dir];

                // 1️⃣ Move straight (cost = 0)
                int nx = cur.x + dx[cur.dir];
                int ny = cur.y + dy[cur.dir];

                if (valid(nx, ny, n, grid)) {
                    int newApples = cur.apples;
                    if (grid[nx][ny] == cur.apples + 1) {
                        newApples++;
                    }

                    if (dp[nx][ny][newApples][cur.dir] > curCost) {
                        dp[nx][ny][newApples][cur.dir] = curCost;
                        dq.addFirst(new State(nx, ny, cur.dir, newApples));
                    }
                }

                // 2️⃣ Right turn + move (cost = 1)
                int newDir = (cur.dir + 1) % 4;
                nx = cur.x + dx[newDir];
                ny = cur.y + dy[newDir];

                if (valid(nx, ny, n, grid)) {
                    int newApples = cur.apples;
                    if (grid[nx][ny] == cur.apples + 1) {
                        newApples++;
                    }

                    if (dp[nx][ny][newApples][newDir] > curCost + 1) {
                        dp[nx][ny][newApples][newDir] = curCost + 1;
                        dq.addLast(new State(nx, ny, newDir, newApples));
                    }
                }
            }

            int ans = INF;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int d = 0; d < 4; d++) {
                        ans = Math.min(ans, dp[i][j][totalApples][d]);
                    }
                }
            }

            System.out.print("#" + tc + " ");
            System.out.println(ans == INF ? -1 : ans);
        }
        sc.close();
    }

    static boolean valid(int x, int y, int n, int[][] grid) {
        return x >= 0 && x < n && y >= 0 && y < n && grid[x][y] != -1;
    }
}
