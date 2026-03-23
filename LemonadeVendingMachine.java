import java.util.Arrays;
import java.util.Scanner;

public class LemonadeVendingMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt(); // Number of slots
            int k = sc.nextInt(); // Required cans
            int[] arr = new int[n];

            // Input the number of cans in each slot
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Sort the array to work with the smallest slots first
            Arrays.sort(arr);

            int ans = 0; // Initialize the number of button presses
            for (int i = 0; i < n; i++) {
                // Check if the remaining slots can provide the required k cans
                if (arr[i] * (n - i) >= k) {
                    ans += k; // Add the required k cans to the answer
                    break;
                } else {
                    ans += arr[i] + 1; // Press this slot arr[i] times, plus 1
                    k -= arr[i];       // Reduce the required cans by the amount collected
                }
            }

            // Output the result for the current test case
            System.out.println(ans);
        }

        sc.close();
    }
}
