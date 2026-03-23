public class AdditiveInverse {

    public static int findAdditiveInverse(int num) {
        int mod = 26;
        return (mod - (num % mod)) % mod;
    }

    public static void main(String[] args) {
        int number = 7; // Example number
        int inverse = findAdditiveInverse(number);
        System.out.println("Additive Inverse of " + number + " is " + inverse);
    }
}
