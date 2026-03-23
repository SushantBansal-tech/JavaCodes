import java.util.Scanner;
import java.util.*;;
public class RostamMaze {
    static int[] dx = {-1, 1, 0, 0};  // Directions for U, D, L, R
    static int[] dy = {0, 0, -1, 1}; 
    static char[] direction = {'U', 'D', 'L', 'R'};
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();  // Number of test cases
        sc.nextLine(); // consume newline
        
        for (int testCase = 0; testCase < t; testCase++) {
            int n = sc.nextInt(); // Number of rows
            int m = sc.nextInt(); // Number of columns
            sc.nextLine(); // consume newline
            
            char[][] grid = new char[n][m];
            boolean[][] visited = new boolean[n][m];
            boolean[][] inCycle = new boolean[n][m];
            boolean[][] onStack = new boolean[n][m];
            
            // Read the grid
            for (int i = 0; i < n; i++) {
                grid[i] = sc.nextLine().toCharArray();
            }
            
            int trappedCount = 0;
            
            // Perform DFS to detect cycles
            Stack<int[]> stack = new Stack<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (!visited[i][j]) {
                        dfs(i, j, grid, visited, inCycle, onStack, stack, n, m);
                    }
                }
            }

            // Count the trapped cells
            trappedCount = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (inCycle[i][j]) {
                        trappedCount++;
                    }
                }
            }

            // Output the result for the test case
            System.out.println(trappedCount);
        }
        
        sc.close();
    }
    
    // DFS function to detect cycles and mark cells in cycles
    public static void dfs(int x, int y, char[][] grid, boolean[][] visited, 
                            boolean[][] inCycle, boolean[][] onStack, 
                            Stack<int[]> stack, int n, int m) {
        
        visited[x][y] = true;
        onStack[x][y] = true;
        stack.push(new int[]{x, y});
        
        // Get direction
        char current = grid[x][y];
        int nx = -1, ny = -1;

        if (current == 'U') {
            nx = x - 1; ny = y;
        } else if (current == 'D') {
            nx = x + 1; ny = y;
        } else if (current == 'L') {
            nx = x; ny = y - 1;
        } else if (current == 'R') {
            nx = x; ny = y + 1;
        } else if (current == '?') {
            for (int i = 0; i < 4; i++) {
                nx = x + dx[i];
                ny = y + dy[i];
                if (nx >= 0 && nx < n && ny >= 0 && ny < m) {
                    dfs(nx, ny, grid, visited, inCycle, onStack, stack, n, m);
                }
            }
        }

        if (nx >= 0 && nx < n && ny >= 0 && ny < m && onStack[nx][ny]) {
            inCycle[x][y] = true;
        }
        
        onStack[x][y] = false;
        stack.pop();
    }
}
