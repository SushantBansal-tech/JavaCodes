//// Multiplicative inverse
// import java.util.Scanner;

// public class MultiplicativeInverse {
    
//     // Function to find GCD and the coefficients of Bezout's identity
//     public static int gcdExtended(int a, int b, int[] xy) {
//         // Base case
//         if (a == 0) {
//             xy[0] = 0; // x
//             xy[1] = 1; // y
//             return b;
//         }

//         int[] temp = new int[2]; // Temporary array for x1 and y1
//         int gcd = gcdExtended(b % a, a, temp);

//         // Update x and y using results of recursion
//         xy[0] = temp[1] - (b / a) * temp[0];
//         xy[1] = temp[0];

//         return gcd;
//     }

//     // Function to find the multiplicative inverse of 'a' under modulo 'm'
//     public static void multiplicativeInverse(int a, int m) {
//         int[] xy = new int[2]; // Array to store x and y
//         int gcd = gcdExtended(a, m, xy);

//         if (gcd != 1) {
//             System.out.println("Multiplicative inverse does not exist because gcd(" + a + ", " + m + ") ≠ 1.");
//         } else {
//             // x might be negative, so convert it to a positive value
//             int inverse = (xy[0] % m + m) % m;
//             System.out.println("The multiplicative inverse of " + a + " modulo " + m + " is: " + inverse);
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         // Input values
//         System.out.print("Enter the value of a: ");
//         int a = sc.nextInt();

//         System.out.print("Enter the value of m: ");
//         int m = sc.nextInt();

//         // Find the multiplicative inverse
//         multiplicativeInverse(a, m);

//         sc.close();
//     }
// }


////Vignere, Vernam and Rail Fence Cipher Implementation
// import java.util.Scanner;

// public class VigenereCipher {

//     // Function to encrypt the plaintext using Vigenere Cipher
//     public static String encrypt(String plaintext, String key) {
//         StringBuilder ciphertext = new StringBuilder();
//         plaintext = plaintext.toUpperCase();
//         key = key.toUpperCase();
//         int keyLength = key.length();

//         for (int i = 0, j = 0; i < plaintext.length(); i++) {
//             char c = plaintext.charAt(i);
//             if (Character.isLetter(c)) {
//                 int shift = key.charAt(j % keyLength) - 'A';
//                 ciphertext.append((char) ((c - 'A' + shift) % 26 + 'A'));
//                 j++;
//             } else {
//                 ciphertext.append(c);
//             }
//         }
//         return ciphertext.toString();
//     }

//     // Function to decrypt the ciphertext using Vigenere Cipher
//     public static String decrypt(String ciphertext, String key) {
//         StringBuilder plaintext = new StringBuilder();
//         ciphertext = ciphertext.toUpperCase();
//         key = key.toUpperCase();
//         int keyLength = key.length();

//         for (int i = 0, j = 0; i < ciphertext.length(); i++) {
//             char c = ciphertext.charAt(i);
//             if (Character.isLetter(c)) {
//                 int shift = key.charAt(j % keyLength) - 'A';
//                 plaintext.append((char) ((c - 'A' - shift + 26) % 26 + 'A'));
//                 j++;
//             } else {
//                 plaintext.append(c);
//             }
//         }
//         return plaintext.toString();
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the plaintext: ");
//         String plaintext = sc.nextLine();
//         System.out.print("Enter the key: ");
//         String key = sc.nextLine();

//         String ciphertext = encrypt(plaintext, key);
//         System.out.println("Encrypted Text: " + ciphertext);

//         String decryptedText = decrypt(ciphertext, key);
//         System.out.println("Decrypted Text: " + decryptedText);

//         sc.close();
//     }
// }

// import java.util.Random;
// import java.util.Scanner;

// public class VernamCipher {

//     // Function to generate a random key for Vernam Cipher
//     public static String generateKey(int length) {
//         Random rand = new Random();
//         StringBuilder key = new StringBuilder();
//         for (int i = 0; i < length; i++) {
//             key.append((char) ('A' + rand.nextInt(26)));
//         }
//         return key.toString();
//     }

//     // Function to encrypt/decrypt the text using Vernam Cipher
//     public static String vernamCipher(String text, String key) {
//         StringBuilder result = new StringBuilder();
//         text = text.toUpperCase();
//         key = key.toUpperCase();

//         for (int i = 0; i < text.length(); i++) {
//             char c = text.charAt(i);
//             if (Character.isLetter(c)) {
//                 result.append((char) ((c - 'A' ^ key.charAt(i) - 'A') + 'A'));
//             } else {
//                 result.append(c);
//             }
//         }
//         return result.toString();
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the plaintext: ");
//         String plaintext = sc.nextLine();

//         String key = generateKey(plaintext.length());
//         System.out.println("Generated Key: " + key);

//         String ciphertext = vernamCipher(plaintext, key);
//         System.out.println("Encrypted Text: " + ciphertext);

//         String decryptedText = vernamCipher(ciphertext, key);
//         System.out.println("Decrypted Text: " + decryptedText);

//         sc.close();
//     }
// }


// import javax.crypto.Cipher;
// import javax.crypto.KeyGenerator;
// import javax.crypto.SecretKey;
// import java.util.Base64;

// public class DESExample {

//     public static void main(String[] args) throws Exception {
//         // Generate a DES key
//         KeyGenerator keyGen = KeyGenerator.getInstance("DES");
//         SecretKey secretKey = keyGen.generateKey();

//         // Plaintext message
//         String plaintext = "HELLODES";

//         // Encrypt the plaintext
//         Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
//         cipher.init(Cipher.ENCRYPT_MODE, secretKey);
//         byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes());
//         String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
//         System.out.println("Encrypted Text: " + encryptedText);

//         // Decrypt the ciphertext
//         cipher.init(Cipher.DECRYPT_MODE, secretKey);
//         byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
//         String decryptedText = new String(decryptedBytes);
//         System.out.println("Decrypted Text: " + decryptedText);
//     }
// }

// public class PolynomialAddition {

//     public static int addPolynomials(int a, int b) {
//         return a ^ b; // XOR for addition
//     }

//     public static void main(String[] args) {
//         int poly1 = 0b10101100; // Example 8-bit polynomial
//         int poly2 = 0b11001001;

//         int result = addPolynomials(poly1, poly2);
//         System.out.printf("Polynomial 1: %8s\n", Integer.toBinaryString(poly1));
//         System.out.printf("Polynomial 2: %8s\n", Integer.toBinaryString(poly2));
//         System.out.printf("Result:      %8s\n", Integer.toBinaryString(result));
//     }
// }


// public class PolynomialMultiplication {

//     static final int MOD = 0x11B; // Irreducible polynomial for GF(2^8)

//     public static int multiply(int a, int b) {
//         int result = 0;

//         while (b > 0) {
//             if ((b & 1) == 1) {
//                 result ^= a; // Add the current term
//             }
//             b >>= 1; // Shift b right
//             a <<= 1; // Multiply a by x
//             if ((a & 0x100) != 0) { // Reduce modulo MOD
//                 a ^= MOD;
//             }
//         }
//         return result;
//     }

//     public static void main(String[] args) {
//         int poly1 = 0x57; // Example
//         int poly2 = 0x83;

//         int product = multiply(poly1, poly2);
//         System.out.printf("Product: %02X\n", product);
//     }
// }
// public class PolynomialInverse {

//     static final int MOD = 0x11B;

//     public static int extendedEuclid(int a, int b) {
//         int t = 0, newT = 1, r = b, newR = a;

//         while (newR != 0) {
//             int quotient = r / newR;
//             int temp = t;
//             t = newT;
//             newT = temp ^ multiply(quotient, newT);
//             temp = r;
//             r = newR;
//             newR = temp ^ multiply(quotient, newR);
//         }
//         return t < 0 ? t + MOD : t;
//     }

//     public static int multiply(int a, int b) {
//         int result = 0;

//         while (b > 0) {
//             if ((b & 1) == 1) result ^= a;
//             a <<= 1;
//             if ((a & 0x100) != 0) a ^= MOD;
//             b >>= 1;
//         }
//         return result;
//     }

//     public static void main(String[] args) {
//         int a = 0x57; // Example polynomial
//         int inverse = extendedEuclid(a, MOD);
//         System.out.printf("Multiplicative Inverse of %02X: %02X\n", a, inverse);
//     }
// }
// import javax.crypto.Cipher;
// import javax.crypto.KeyGenerator;
// import javax.crypto.SecretKey;
// import java.util.Base64;

// public class AESExample {

//     public static void main(String[] args) throws Exception {
//         // Generate AES Key
//         KeyGenerator keyGen = KeyGenerator.getInstance("AES");
//         keyGen.init(128);
//         SecretKey secretKey = keyGen.generateKey();

//         // Initialize Cipher
//         Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

//         // Plaintext
//         String plaintext = "HELLOAES";

//         // Encrypt
//         cipher.init(Cipher.ENCRYPT_MODE, secretKey);
//         byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes());
//         String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
//         System.out.println("Encrypted Text: " + encryptedText);

//         // Decrypt
//         cipher.init(Cipher.DECRYPT_MODE, secretKey);
//         byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
//         String decryptedText = new String(decryptedBytes);
//         System.out.println("Decrypted Text: " + decryptedText);
//     }
// }
// import java.util.Scanner;

// public class HillCipher {

//     // Encrypt plaintext
//     public static String encrypt(String plaintext, int[][] keyMatrix, int n) {
//         plaintext = plaintext.toUpperCase().replaceAll("[^A-Z]", "");
//         while (plaintext.length() % n != 0) {
//             plaintext += "X"; // Padding with 'X' if needed
//         }

//         StringBuilder cipherText = new StringBuilder();

//         for (int i = 0; i < plaintext.length(); i += n) {
//             int[] plainVector = new int[n];
//             for (int j = 0; j < n; j++) {
//                 plainVector[j] = plaintext.charAt(i + j) - 'A';
//             }

//             // Multiply keyMatrix with plainVector
//             int[] cipherVector = new int[n];
//             for (int row = 0; row < n; row++) {
//                 cipherVector[row] = 0;
//                 for (int col = 0; col < n; col++) {
//                     cipherVector[row] += keyMatrix[row][col] * plainVector[col];
//                 }
//                 cipherVector[row] %= 26;
//             }

//             for (int value : cipherVector) {
//                 cipherText.append((char) (value + 'A'));
//             }
//         }

//         return cipherText.toString();
//     }

//     // Main method
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         // Input key matrix size
//         System.out.print("Enter key matrix size (n x n): ");
//         int n = scanner.nextInt();

//         // Input key matrix
//         System.out.println("Enter the key matrix (" + n + "x" + n + "):");
//         int[][] keyMatrix = new int[n][n];
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 keyMatrix[i][j] = scanner.nextInt();
//             }
//         }

//         // Input plaintext
//         scanner.nextLine(); // Consume newline
//         System.out.print("Enter the plaintext: ");
//         String plaintext = scanner.nextLine();

//         // Encrypt and display ciphertext
//         String ciphertext = encrypt(plaintext, keyMatrix, n);
//         System.out.println("Ciphertext: " + ciphertext);
//     }
// }
// import java.util.Scanner;

// public class HillCipher3x3 {

//     // Function to calculate modular inverse of a number under modulo 26
//     public static int modInverse(int a, int m) {
//         a = a % m;
//         for (int x = 1; x < m; x++) {
//             if ((a * x) % m == 1) {
//                 return x;
//             }
//         }
//         return -1; // Modular inverse does not exist
//     }

//     // Function to compute the determinant of a 3x3 matrix modulo 26
//     public static int findDeterminant(int[][] matrix) {
//         int det = (matrix[0][0] * (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1])
//                  - matrix[0][1] * (matrix[1][0] * matrix[2][2] - matrix[1][2] * matrix[2][0])
//                  + matrix[0][2] * (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0])) % 26;

//         if (det < 0) {
//             det += 26;
//         }
//         return det;
//     }

//     // Function to compute the adjugate matrix of a 3x3 matrix
//     public static int[][] findAdjugate(int[][] matrix) {
//         int[][] adj = new int[3][3];

//         adj[0][0] = (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1]) % 26;
//         adj[0][1] = -(matrix[1][0] * matrix[2][2] - matrix[1][2] * matrix[2][0]) % 26;
//         adj[0][2] = (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0]) % 26;

//         adj[1][0] = -(matrix[0][1] * matrix[2][2] - matrix[0][2] * matrix[2][1]) % 26;
//         adj[1][1] = (matrix[0][0] * matrix[2][2] - matrix[0][2] * matrix[2][0]) % 26;
//         adj[1][2] = -(matrix[0][0] * matrix[2][1] - matrix[0][1] * matrix[2][0]) % 26;

//         adj[2][0] = (matrix[0][1] * matrix[1][2] - matrix[0][2] * matrix[1][1]) % 26;
//         adj[2][1] = -(matrix[0][0] * matrix[1][2] - matrix[0][2] * matrix[1][0]) % 26;
//         adj[2][2] = (matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0]) % 26;

//         for (int i = 0; i < 3; i++) {
//             for (int j = 0; j < 3; j++) {
//                 if (adj[i][j] < 0) {
//                     adj[i][j] += 26;
//                 }
//             }
//         }
//         return adj;
//     }

//     // Function to compute the inverse of a 3x3 matrix modulo 26
//     public static int[][] inverseMatrix(int[][] keyMatrix) {
//         int det = findDeterminant(keyMatrix);
//         int detInverse = modInverse(det, 26);
//         if (detInverse == -1) {
//             throw new IllegalArgumentException("Matrix is not invertible under mod 26.");
//         }

//         int[][] adj = findAdjugate(keyMatrix);

//         int[][] inverse = new int[3][3];
//         for (int i = 0; i < 3; i++) {
//             for (int j = 0; j < 3; j++) {
//                 inverse[i][j] = (adj[i][j] * detInverse) % 26;
//                 if (inverse[i][j] < 0) {
//                     inverse[i][j] += 26;
//                 }
//             }
//         }
//         return inverse;
//     }

//     // Function to decrypt the ciphertext
//     public static String decrypt(String ciphertext, int[][] inverseKeyMatrix) {
//         StringBuilder plainText = new StringBuilder();

//         for (int i = 0; i < ciphertext.length(); i += 3) {
//             int[] cipherVector = new int[3];
//             for (int j = 0; j < 3; j++) {
//                 cipherVector[j] = ciphertext.charAt(i + j) - 'A';
//             }

//             // Multiply inverseKeyMatrix with cipherVector
//             int[] plainVector = new int[3];
//             for (int row = 0; row < 3; row++) {
//                 plainVector[row] = 0;
//                 for (int col = 0; col < 3; col++) {
//                     plainVector[row] += inverseKeyMatrix[row][col] * cipherVector[col];
//                 }
//                 plainVector[row] %= 26;
//                 if (plainVector[row] < 0) {
//                     plainVector[row] += 26;
//                 }
//             }

//             for (int value : plainVector) {
//                 plainText.append((char) (value + 'A'));
//             }
//         }

//         return plainText.toString();
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         // Input 3x3 key matrix
//         System.out.println("Enter the 3x3 key matrix (row by row):");
//         int[][] keyMatrix = new int[3][3];
//         for (int i = 0; i < 3; i++) {
//             for (int j = 0; j < 3; j++) {
//                 keyMatrix[i][j] = scanner.nextInt();
//             }
//         }

//         // Input ciphertext
//         System.out.print("Enter the ciphertext: ");
//         String ciphertext = scanner.next().toUpperCase().replaceAll("[^A-Z]", "");

//         // Compute inverse matrix
//         int[][] inverseKeyMatrix = inverseMatrix(keyMatrix);

//         // Decrypt and display plaintext
//         String plaintext = decrypt(ciphertext, inverseKeyMatrix);
//         System.out.println("Decrypted Plaintext: " + plaintext);
//     }
// }
