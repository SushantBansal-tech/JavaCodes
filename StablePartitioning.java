import java.util.*;
import java.util.stream.Collectors;
import j

public class UniqueImpressions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Number of test cases
        int t = sc.nextInt();
        StringBuilder result = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            // Store ranges (l, r)
            int[][] ranges = new int[n][2];
            Map<Integer, List<Integer>> rangeMap = new HashMap<>();
            
            for (int i = 0; i < n; i++) {
                int l = sc.nextInt();
                int r = sc.nextInt();
                ranges[i][0] = l;
                ranges[i][1] = r;
                
                // Populate the rangeMap for easy access later
                for (int j = l; j <= r; j++) {
                    rangeMap.putIfAbsent(j, new ArrayList<>());
                    rangeMap.get(j).add(i); // Store all indices sharing this number
                }
            }
            
            // Result for this test case
            char[] binaryResult = new char[n];
            Arrays.fill(binaryResult, '0'); // Initialize as '0'
            
            for (int i = 0; i < n; i++) {
                int l = ranges[i][0];
                int r = ranges[i][1];
                
                boolean isUnique = false;
                
                // Check if a number in range [l, r] is unique
                for (int x = l; x <= r; x++) {
                    List<Integer> indices = rangeMap.get(x);
                    if (indices.size() == 1 && indices.contains(i)) {
                        // If this number x only maps to the current index, it's unique
                        isUnique = true;
                        break;
                    }
                }
                
                // Mark the current impression as unique or not
                binaryResult[i] = isUnique ? '1' : '0';
            }
            
            // Append result for this test case
            result.append(binaryResult).append("\n");
        }
        
        // Print all results
        System.out.print(result);
    }
}
