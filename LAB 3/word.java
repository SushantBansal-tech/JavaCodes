//package LAB 3;

import java.util.*;

public class word {
    public static String[] tokenizeParagraph(String paragraph) {
        String[] words = paragraph.split("\\s+");
        Set<String> uniqueSortedWords = new TreeSet<>(Arrays.asList(words));
        return uniqueSortedWords.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String paragraph = "This is an example paragraph with some duplicate words. Example words are in this paragraph.";
        String[] result = tokenizeParagraph(paragraph);

        for (String word : result) {
            System.out.println(word);
        }
    }
}

