import java.util.Scanner;

public class PolynomialRepresentation {

    // Function to convert an 8-bit integer to polynomial representation
    static String toPolynomialRepresentation(int value) {
        StringBuilder poly = new StringBuilder();
        for (int i = 7; i >= 0; --i) {
            if ((value >> i & 1) == 1) {
                if (poly.length() > 0) {
                    poly.append(" + ");
                }
                poly.append("x^").append(i);
            }
        }
        return poly.length() == 0 ? "0" : poly.toString();
    }

    // Function to add two 8-bit integers using XOR (for polynomial addition without carry)
    static int addPolynomials(int a, int b) {
        return a ^ b;
    }

    // Function to convert an 8-bit integer to binary representation
    static String toBinaryRepresentation(int value) {
        return String.format("%8s", Integer.toBinaryString(value)).replace(' ', '0');
    }

    // Main method to run the program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two 8-bit words from the user
        System.out.print("Enter the first 8-bit word (in binary, e.g., 11001010): ");
        String input1 = sc.next();
        int word1 = Integer.parseInt(input1, 2);  // Convert binary string to integer

        System.out.print("Enter the second 8-bit word (in binary, e.g., 10110101): ");
        String input2 = sc.next();
        int word2 = Integer.parseInt(input2, 2);  // Convert binary string to integer

        // Print polynomial representations
        System.out.println("Polynomial Representation of word1: " + toPolynomialRepresentation(word1));
        System.out.println("Polynomial Representation of word2: " + toPolynomialRepresentation(word2));

        // Add the two 8-bit words (XOR operation)
        int result = addPolynomials(word1, word2);

        // Print binary representation of the result
        System.out.println("Binary Representation of result: " + toBinaryRepresentation(result));

        // Print polynomial representation of the result
        System.out.println("Polynomial Representation of result: " + toPolynomialRepresentation(result));
    }
}
