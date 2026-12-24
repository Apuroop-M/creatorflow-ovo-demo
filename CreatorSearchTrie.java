import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Prefix Trie for O(m) instant autocomplete across creator names, brands, and tags.
 * - insert(token, dealId): O(k) where k = token length
 * - searchPrefix(prefix):  O(m) where m = prefix length
 */
public class CreatorSearchTrie {
    private static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        Set<String> dealIds = new HashSet<>();
    }

    private final TrieNode root = new TrieNode();

    public void insert(String token, String dealId) {
        if (token == null || token.isBlank()) return;
        TrieNode curr = root;
        for (char ch : token.toLowerCase().trim().toCharArray()) {
            curr = curr.children.computeIfAbsent(ch, k -> new TrieNode());
            curr.dealIds.add(dealId);
        }
    }

    public Set<String> searchPrefix(String prefix) {
        if (prefix == null || prefix.isBlank()) return Collections.emptySet();
        TrieNode curr = root;
        for (char ch : prefix.toLowerCase().trim().toCharArray()) {
            curr = curr.children.get(ch);
            if (curr == null) return Collections.emptySet();
        }
        return new HashSet<>(curr.dealIds);
    }
}
