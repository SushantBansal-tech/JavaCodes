import java.util.Scanner;

public class PolynomialMultiplicationGF2 {

    // Function to convert an 8-bit binary string to an integer
    static int binaryToUInt8(String binary) {
        return Integer.parseInt(binary, 2);
    }

    // Function to convert an integer to polynomial representation
    static String polyRepresentation(int poly) {
        StringBuilder result = new StringBuilder();
        for (int i = 7; i >= 0; --i) {
            if ((poly & (1 << i)) != 0) {
                if (result.length() > 0) result.append(" + ");
                result.append(i == 0 ? "1" : "x^" + i);
            }
        }
        return result.length() == 0 ? "0" : result.toString();
    }

    // Function to multiply two polynomials in GF(2) using a fixed irreducible polynomial
    static int gf2Multiply(int a, int b) {
        int result = 0;
        int irreduciblePoly = 0x1B;  // x^8 + x^4 + x^3 + x + 1

        while (b != 0) {
            if ((b & 1) != 0) result ^= a;
            boolean highBit = (a & 0x80) != 0;
            a <<= 1;
            if (highBit) a ^= irreduciblePoly;
            b >>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two 8-bit binary strings from the user
        System.out.print("Enter the first 8-bit polynomial (in binary, e.g., 11001010): ");
        String binPoly1 = sc.next();
        System.out.print("Enter the second 8-bit polynomial (in binary, e.g., 10110101): ");
        String binPoly2 = sc.next();

        if (binPoly1.length() != 8 || binPoly2.length() != 8) {
            System.out.println("Error: Please enter valid 8-bit binary strings.");
            return;
        }

        int poly1 = binaryToUInt8(binPoly1);
        int poly2 = binaryToUInt8(binPoly2);

        int result = gf2Multiply(poly1, poly2);

        // Print polynomial representations
        System.out.println("Polynomial 1: " + polyRepresentation(poly1));
        System.out.println("Polynomial 2: " + polyRepresentation(poly2));
        System.out.println("Result in binary: " + String.format("%8s", Integer.toBinaryString(result)).replace(' ', '0'));
        System.out.println("Result in polynomial: " + polyRepresentation(result));
    }
}
