import java.util.*;

public class Tree1 {

    static int h, w, C;
    static int[][] grid;
    static int startX, startY;

    // Directions for moving in the grid
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int T = sc.nextInt();
            while (T-- > 0) {
                h = sc.nextInt();
                w = sc.nextInt();
                C = sc.nextInt();

                grid = new int[h][w];
                startX = -1; 
                startY = -1;

                for (int i = 0; i < h; i++) {
                    for (int j = 0; j < w; j++) {
                        grid[i][j] = sc.nextInt();
                        if (grid[i][j] == 2) {
                            startX = i;
                            startY = j;
                        }
                    }
                }

                // Binary Search for the Maximum Goods
                // Lower bound 0, Upper bound C (Since cost >= goods, you can't carry more than C)
                int low = 0, high = C; 
                int ans = 0;

                while (low <= high) {
                    int mid = low + (high - low) / 2;
                    if (canDeliver(mid)) {
                        ans = mid;      // This amount is possible, try higher
                        low = mid + 1;
                    } else {
                        high = mid - 1; // Too expensive, try lower
                    }
                }

                System.out.println(ans);
            }
        }
    }

    // Dijkstra's Algorithm to check if it's possible to deliver EXACTLY 'targetGoods'
    static boolean canDeliver(int targetGoods) {
        // Priority Queue stores: {cost, r, c, current_load}
        // Ordered by cost (min-heap)
        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        // 3D Distance array: dist[row][col][current_load]
        // Stores minimum cost to reach cell (r,c) carrying specific load
        int[][][] minCost = new int[h][w][targetGoods + 1];

        // Initialize with Infinity
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                Arrays.fill(minCost[i][j], Integer.MAX_VALUE);
            }
        }

        // Initial State
        minCost[startX][startY][0] = 0;
        pq.add(new Node(0, startX, startY, 0));

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            // Optimization: If we found a cheaper way to this state already, skip
            if (curr.cost > minCost[curr.r][curr.c][curr.load]) continue;
            
            // Optimization: If cost exceeds budget, stop this path
            if (curr.cost > C) continue;

            // CHECK SUCCESS: Reached Airport with the target amount of goods
            if (grid[curr.r][curr.c] == 4 && curr.load == targetGoods) {
                return true;
            }

            // --- OPTION 1: MOVE ---
            for (int i = 0; i < 4; i++) {
                int nx = curr.r + dx[i];
                int ny = curr.c + dy[i];

                if (nx >= 0 && nx < h && ny >= 0 && ny < w && grid[nx][ny] != 1) {
                    // Cost formula: 1 (base move) + current_load
                    int nextCost = curr.cost + 1 + curr.load; 

                    if (nextCost <= C && nextCost < minCost[nx][ny][curr.load]) {
                        minCost[nx][ny][curr.load] = nextCost;
                        pq.add(new Node(nextCost, nx, ny, curr.load));
                    }
                }
            }

            // --- OPTION 2: PICK UP GOODS (Warehouse Logic) ---
            // If at a warehouse (3) or Start (2) (sometimes Start acts as a depot, depending on rules)
            // Assuming strictly Warehouse (3) for pickup based on previous logic.
            // We simulate picking up 1 unit at a time with 0 cost (instant loading).
            if (grid[curr.r][curr.c] == 3 && curr.load < targetGoods) {
                int nextLoad = curr.load + 1;
                // Loading itself costs 0, but changes state
                if (curr.cost < minCost[curr.r][curr.c][nextLoad]) {
                    minCost[curr.r][curr.c][nextLoad] = curr.cost;
                    pq.add(new Node(curr.cost, curr.r, curr.c, nextLoad));
                }
            }
        }

        return false;
    }

    // Helper class for Priority Queue
    static class Node implements Comparable<Node> {
        int cost, r, c, load;

        public Node(int cost, int r, int c, int load) {
            this.cost = cost;
            this.r = r;
            this.c = c;
            this.load = load;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
        }
    }
}