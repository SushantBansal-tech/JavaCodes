// import java.util.Scanner;

// public class PlayfairCipher {

//     private static char[][] keyTable = new char[5][5];
//     private static String key;

//     // Generate the key matrix
//     private static void generateKeyMatrix(String keyString) {
//         key = keyString.toUpperCase().replaceAll("[^A-Z]", "").replace('J', 'I');
//         boolean[] used = new boolean[26];
//         used['J' - 'A'] = true; // Treat 'J' as 'I'
//         int x = 0, y = 0;

//         for (char c : key.toCharArray()) {
//             if (!used[c - 'A']) {
//                 keyTable[x][y++] = c;
//                 used[c - 'A'] = true;
//                 if (y == 5) {
//                     y = 0;
//                     x++;
//                 }
//             }
//         }

//         for (char c = 'A'; c <= 'Z'; c++) {
//             if (!used[c - 'A']) {
//                 keyTable[x][y++] = c;
//                 if (y == 5) {
//                     y = 0;
//                     x++;
//                 }
//             }
//         }
//     }

//     // Prepare the plaintext
//     private static String prepareText(String text) {
//         text = text.toUpperCase().replaceAll("[^A-Z]", "").replace('J', 'I');
//         StringBuilder prepared = new StringBuilder();

//         for (int i = 0; i < text.length(); i++) {
//             char a = text.charAt(i);
//             if (i + 1 < text.length() && a == text.charAt(i + 1)) {
//                 prepared.append(a).append('X');
//             } else {
//                 prepared.append(a);
//                 if (i + 1 < text.length()) {
//                     prepared.append(text.charAt(++i));
//                 } else {
//                     prepared.append('X');
//                 }
//             }
//         }
//         return prepared.toString();
//     }

//     // Find position in key matrix
//     private static int[] findPosition(char c) {
//         for (int i = 0; i < 5; i++) {
//             for (int j = 0; j < 5; j++) {
//                 if (keyTable[i][j] == c) {
//                     return new int[] { i, j };
//                 }
//             }
//         }
//         return null;
//     }

//     // Encrypt the plaintext
//     private static String encrypt(String plaintext) {
//         String preparedText = prepareText(plaintext);
//         StringBuilder cipherText = new StringBuilder();

//         for (int i = 0; i < preparedText.length(); i += 2) {
//             int[] pos1 = findPosition(preparedText.charAt(i));
//             int[] pos2 = findPosition(preparedText.charAt(i + 1));

//             if (pos1[0] == pos2[0]) { // Same row
//                 cipherText.append(keyTable[pos1[0]][(pos1[1] + 1) % 5]);
//                 cipherText.append(keyTable[pos2[0]][(pos2[1] + 1) % 5]);
//             } else if (pos1[1] == pos2[1]) { // Same column
//                 cipherText.append(keyTable[(pos1[0] + 1) % 5][pos1[1]]);
//                 cipherText.append(keyTable[(pos2[0] + 1) % 5][pos2[1]]);
//             } else { // Rectangle
//                 cipherText.append(keyTable[pos1[0]][pos2[1]]);
//                 cipherText.append(keyTable[pos2[0]][pos1[1]]);
//             }
//         }
//         return cipherText.toString();
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         System.out.print("Enter the key for Playfair Cipher: ");
//         String keyString = scanner.nextLine();

//         System.out.print("Enter the plaintext: ");
//         String plaintext = scanner.nextLine();

//         generateKeyMatrix(keyString);
//         String cipherText = encrypt(plaintext);

//         System.out.println("Encrypted Text: " + cipherText);
//     }
// }






import java.math.BigInteger;
import java.util.Random;
import java.util.Scanner;

public class RSA {

    private BigInteger n, d, e;

    // RSA key generation
    public void generateKeys(int bitLength) {
        Random rand = new Random();
        BigInteger p = BigInteger.probablePrime(bitLength, rand);
        BigInteger q = BigInteger.probablePrime(bitLength, rand);

        n = p.multiply(q); // n = p * q
        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));

        e = BigInteger.valueOf(65537); // Common choice for e
        while (!phi.gcd(e).equals(BigInteger.ONE)) {
            e = e.add(BigInteger.TWO); // Ensure e is coprime with phi
        }

        d = e.modInverse(phi); // Private key
    }

    // Encrypt a message
    public BigInteger encrypt(BigInteger message) {
        return message.modPow(e, n);
    }

    // Decrypt a message
    public BigInteger decrypt(BigInteger cipher) {
        return cipher.modPow(d, n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RSA rsa = new RSA();

        // Generate RSA keys
        System.out.print("Enter bit length for RSA key generation: ");
        int bitLength = scanner.nextInt();
        rsa.generateKeys(bitLength);

        System.out.println("Public Key (e, n): (" + rsa.e + ", " + rsa.n + ")");
        System.out.println("Private Key (d, n): (" + rsa.d + ", " + rsa.n + ")");

        // Encrypt
        System.out.print("Enter a message (numeric): ");
        BigInteger message = scanner.nextBigInteger();
        BigInteger encrypted = rsa.encrypt(message);
        System.out.println("Encrypted Message: " + encrypted);

        // Decrypt
        BigInteger decrypted = rsa.decrypt(encrypted);
        System.out.println("Decrypted Message: " + decrypted);
    }
}

