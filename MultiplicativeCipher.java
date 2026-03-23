import java.util.Scanner;

public class PlayfairCipher {

    private static void generateKeyTable(String key, char[][] keyMatrix) {
        boolean[] alphabets = new boolean[26];
        key = key.replaceAll("j", "i") + "abcdefghijklmnopqrstuvwxyz";
        int i = 0, j = 0;

        for (char c : key.toCharArray()) {
            if (!alphabets[c - 'a']) {
                keyMatrix[i][j] = c;
                alphabets[c - 'a'] = true;
                j++;
                if (j == 5) {
                    j = 0;
                    i++;
                }
            }
            if (i == 5) break;
        }
    }

    private static void search(char[][] keyMatrix, char a, char b, int[] pos) {
        if (a == 'j') a = 'i';
        if (b == 'j') b = 'i';

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyMatrix[i][j] == a) {
                    pos[0] = i;
                    pos[1] = j;
                }
                if (keyMatrix[i][j] == b) {
                    pos[2] = i;
                    pos[3] = j;
                }
            }
        }
    }

    private static String processText(String text) {
        text = text.replaceAll("[^a-zA-Z]", "").toLowerCase().replace("j", "i");

        StringBuilder processedText = new StringBuilder(text);
        for (int i = 0; i < processedText.length(); i += 2) {
            if (i + 1 == processedText.length() || processedText.charAt(i) == processedText.charAt(i + 1)) {
                processedText.insert(i + 1, 'x');
            }
        }

        if (processedText.length() % 2 != 0) {
            processedText.append('x');
        }

        return processedText.toString();
    }

    private static String encryptDecrypt(String text, String key, boolean encrypt) {
        char[][] keyMatrix = new char[5][5];
        generateKeyTable(key, keyMatrix);
        StringBuilder result = new StringBuilder();

        text = processText(text);

        for (int i = 0; i < text.length(); i += 2) {
            int[] pos = new int[4];
            search(keyMatrix, text.charAt(i), text.charAt(i + 1), pos);

            if (pos[0] == pos[2]) { // Same row
                result.append(keyMatrix[pos[0]][(pos[1] + (encrypt ? 1 : 4)) % 5]);
                result.append(keyMatrix[pos[0]][(pos[3] + (encrypt ? 1 : 4)) % 5]);
            } else if (pos[1] == pos[3]) { // Same column
                result.append(keyMatrix[(pos[0] + (encrypt ? 1 : 4)) % 5][pos[1]]);
                result.append(keyMatrix[(pos[2] + (encrypt ? 1 : 4)) % 5][pos[1]]);
            } else { // Rectangle swap
                result.append(keyMatrix[pos[0]][pos[3]]);
                result.append(keyMatrix[pos[2]][pos[1]]);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the key:");
        String key = scanner.nextLine();

        System.out.println("Enter the text to encrypt:");
        String text = scanner.nextLine();

        String encrypted = encryptDecrypt(text, key, true);
        System.out.println("Encrypted Text: " + encrypted);

        String decrypted = encryptDecrypt(encrypted, key, false);
        System.out.println("Decrypted Text: " + decrypted);

        scanner.close();
    }
}
