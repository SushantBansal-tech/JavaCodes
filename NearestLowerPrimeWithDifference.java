import java.util.*;

public class NearestLowerPrimeWithDifference {
    
    static final int LIMIT = (int) Math.sqrt(2_000_000_000) + 1; // sqrt(2 * 10^9)
    static TreeSet<Long> primes = new TreeSet<>();

    // Sieve of Eratosthenes to precompute primes up to sqrt(2*10^9)
    public static void sieve() {
        boolean[] isPrime = new boolean[LIMIT + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i <= LIMIT; i++) {
            if (isPrime[i]) {
                primes.add((long) i); // Store only primes in a set
                for (int j = i * i; j <= LIMIT; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    // Function to check if a number is prime (efficiently for large numbers)
    public static boolean isPrime(long num) {
        if (num < 2) return false;
        if (primes.contains(num)) return true; // If in precomputed set
        for (long p : primes) {
            if (p * p > num) break;
            if (num % p == 0) return false;
        }
        return true;
    }

    // Function to find the nearest prime less than n with difference ≥ 2
    public static long nearestLowerPrime(long n) {
        Long prime = primes.floor(n - 2); // Find the largest prime ≤ (n-2)
        if (prime == null) return -1;
        return prime;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sieve(); // Precompute primes

        long n = sc.nextLong();
        int sum = 0;

        while (n >= 2) {
            if (isPrime(n)) break; // If n itself is prime, stop
            long prime = nearestLowerPrime(n);
            if (prime == -1) break;
            sum += 1;
            n = n - prime;
        }
        System.out.println(sum + 1);
        sc.close();
    }
}
