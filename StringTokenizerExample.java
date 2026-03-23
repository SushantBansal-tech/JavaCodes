import java.util.StringTokenizer;

public class StringTokenizerExample {
    public static void main(String[] args) {
        // Example 1: Using default delimiters (whitespace)
        String str1 = "This is a test";
        StringTokenizer st1 = new StringTokenizer(str1);
        while (st1.hasMoreTokens()) {
            System.out.println(st1.nextToken());
        }

        // Example 2: Using custom delimiters
        String str2 = "apple,banana;cherry|date";
        StringTokenizer st2 = new StringTokenizer(str2, ",;|");
        while (st2.hasMoreTokens()) {
            System.out.println(st2.nextToken());
        }

        // Example 3: Using custom delimiters and returning delimiters as tokens
        String str3 = "one:two:three";
        StringTokenizer st3 = new StringTokenizer(str3, ":", true);
        while (st3.hasMoreTokens()) {
            System.out.println(st3.nextToken());
        }

        // Example 4: Using nextToken(String delim) method
        String str4 = "red/green/blue";
        StringTokenizer st4 = new StringTokenizer(str4, "/");
        while (st4.hasMoreTokens()) {
            System.out.println(st4.nextToken());
        }
        // Changing delimiters dynamically
        StringTokenizer st5 = new StringTokenizer(str4, "/");
        System.out.println(st5.nextToken("/")); // red
        System.out.println(st5.nextToken("/")); // green
        System.out.println(st5.nextToken("/")); // blue
    }
}
