import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEndOfWord;
    List<ProductInfo> products = new ArrayList<>(); // store matched products here
}

class ProductInfo {
    String productName;
    int frequency;      // search frequency
    double personalizationScore;
    double contextScore;

    public ProductInfo(String name, int freq, double personal, double context) {
        this.productName = name;
        this.frequency = freq;
        this.personalizationScore = personal;
        this.contextScore = context;
    }

    public double getTotalScore() {
        // Weighted scoring
        return frequency * 0.5 + personalizationScore * 0.3 + contextScore * 0.2;
    }
}

class ProductTrie {
    private TrieNode root;

    public ProductTrie() {
        root = new TrieNode();
    }

    // Insert product into Trie
    public void insert(String product, int frequency, double personal, double context) {
        TrieNode node = root;
        for (char c : product.toLowerCase().toCharArray()) {
            node = node.children.computeIfAbsent(c, k -> new TrieNode());
        }
        node.isEndOfWord = true;
        node.products.add(new ProductInfo(product, frequency, personal, context));
    }

    // Search for autosuggestions
    public List<String> getSuggestions(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toLowerCase().toCharArray()) {
            node = node.children.get(c);
            if (node == null) return Collections.emptyList();
        }

        // DFS to get all suggestions under this node
        List<ProductInfo> allProducts = new ArrayList<>();
        collectProducts(node, allProducts);

        // Sort by total score (context-aware + personalization)
        allProducts.sort((a, b) -> Double.compare(b.getTotalScore(), a.getTotalScore()));

        List<String> result = new ArrayList<>();
        for (ProductInfo p : allProducts) {
            result.add(p.productName);
        }
        return result;
    }

    private void collectProducts(TrieNode node, List<ProductInfo> result) {
        result.addAll(node.products);
        for (TrieNode child : node.children.values()) {
            collectProducts(child, result);
        }
    }
}

public class FlipkartAutoSuggest {
    public static void main(String[] args) {
        ProductTrie trie = new ProductTrie();

        // Insert products (frequency, personalization, contextScore)
        trie.insert("Mobile Phone", 500, 0.9, 0.8);
        trie.insert("Mobile Cover", 300, 0.7, 0.5);
        trie.insert("Smartphone", 400, 0.85, 0.9);
        trie.insert("Shoes", 250, 0.6, 0.4);
        trie.insert("Shirt", 200, 0.5, 0.3);

        // Search suggestions
        System.out.println(trie.getSuggestions("Mo")); 
    }
}
