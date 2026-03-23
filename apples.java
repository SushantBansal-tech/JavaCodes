import java.util.*;

public class apples {

    static class State implements Comparable<State> {
        int turns, x, y, dir, apples;

        State(int turns, int x, int y, int dir, int apples) {
            this.turns = turns;
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.apples = apples;
        }

        @Override
        public int compareTo(State other) {
            return Integer.compare(this.turns, other.turns);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        // Directions: 0=Right, 1=Down, 2=Left, 3=Up
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};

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

            // dp[x][y][applesEaten][direction] = min turns
            int[][][][] dp = new int[n][n][totalApples + 1][4];
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    for (int a = 0; a <= totalApples; a++)
                        Arrays.fill(dp[i][j][a], Integer.MAX_VALUE);

            PriorityQueue<State> pq = new PriorityQueue<>();

            int startApples = (grid[0][0] == 1) ? 1 : 0;
            dp[0][0][startApples][0] = 0;
            pq.offer(new State(0, 0, 0, 0, startApples));

            while (!pq.isEmpty()) {
                State cur = pq.poll();

                if (dp[cur.x][cur.y][cur.apples][cur.dir] < cur.turns)
                    continue;

                // Move straight
                int nx = cur.x + dx[cur.dir];
                int ny = cur.y + dy[cur.dir];

                if (valid(nx, ny, n, grid)) {
                    int newApples = cur.apples;
                    if (grid[nx][ny] == cur.apples + 1) {
                        newApples++;
                    }

                    if (dp[nx][ny][newApples][cur.dir] > cur.turns) {
                        dp[nx][ny][newApples][cur.dir] = cur.turns;
                        pq.offer(new State(cur.turns, nx, ny, cur.dir, newApples));
                    }
                }

                // Right turn
                int newDir = (cur.dir + 1) % 4;
                nx = cur.x + dx[newDir];
                ny = cur.y + dy[newDir];

                if (valid(nx, ny, n, grid)) {
                    int newApples = cur.apples;
                    if (grid[nx][ny] == cur.apples + 1) {
                        newApples++;
                    }

                    if (dp[nx][ny][newApples][newDir] > cur.turns + 1) {
                        dp[nx][ny][newApples][newDir] = cur.turns + 1;
                        pq.offer(new State(cur.turns + 1, nx, ny, newDir, newApples));
                    }
                }
            }

            int ans = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int d = 0; d < 4; d++) {
                        ans = Math.min(ans, dp[i][j][totalApples][d]);
                    }
                }
            }

            System.out.print("#" + tc + " ");
            System.out.println(ans == Integer.MAX_VALUE ? -1 : ans);
        }

        sc.close();
    }

    static boolean valid(int x, int y, int n, int[][] grid) {
        return x >= 0 && x < n && y >= 0 && y < n && grid[x][y] != -1;
    }
}
