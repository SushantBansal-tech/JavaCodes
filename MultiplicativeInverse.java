public class MultiplicativeInverse {

    // Function to find gcd of a and b
    public static int gcdExtended(int a, int b, int[] x, int[] y) {
        // Base case
        if (a == 0) {
            x[0] = 0;
            y[0] = 1;
            return b;
        }

        // Recursive case
        int[] x1 = new int[1];
        int[] y1 = new int[1];
        int gcd = gcdExtended(b % a, a, x1, y1);

        x[0] = y1[0] - (b / a) * x1[0];
        y[0] = x1[0];

        return gcd;
    }

    // Function to find modulo inverse of a
    public static int modInverse(int a, int m) {
        int[] x = new int[1];
        int[] y = new int[1];
        int gcd = gcdExtended(a, m, x, y);

        if (gcd != 1) {
            throw new ArithmeticException("Inverse doesn't exist");
        } else {
            // m is added to handle negative x
            return (x[0] % m + m) % m;
        }
    }

    public static void main(String[] args) {
        int number = 7; // Example number
        int mod = 26;
        int inverse = modInverse(number, mod);
        System.out.println("Multiplicative Inverse of " + number + " modulo " + mod + " is " + inverse);
    }
}
