package chatbot;

import java.util.*;

/**
 * Lightweight NLP utility class.
 * Handles: tokenization, stopword removal, normalization,
 * and vector-space (bag-of-words + cosine similarity) matching.
 * This is the "NLP + ML logic" layer of the chatbot.
 */
public class NLPProcessor {

    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "a", "an", "the", "is", "are", "am", "do", "does", "did", "was", "were",
            "i", "you", "he", "she", "it", "we", "they", "my", "your", "me", "to",
            "of", "in", "on", "for", "and", "or", "please", "can", "could", "would",
            "will", "shall", "how", "what", "tell", "about"
    ));

    /** Cleans and tokenizes a sentence into normalized words. */
    public List<String> tokenize(String text) {
        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").trim();
        List<String> tokens = new ArrayList<>();
        for (String word : cleaned.split("\\s+")) {
            if (!word.isEmpty() && !STOP_WORDS.contains(word)) {
                tokens.add(stem(word));
            }
        }
        return tokens;
    }

    /** Very small rule-based stemmer (handles common suffixes). */
    private String stem(String word) {
        if (word.endsWith("ing") && word.length() > 5) return word.substring(0, word.length() - 3);
        if (word.endsWith("ies") && word.length() > 4) return word.substring(0, word.length() - 3) + "y";
        if (word.endsWith("es") && word.length() > 4) return word.substring(0, word.length() - 2);
        if (word.endsWith("s") && word.length() > 3) return word.substring(0, word.length() - 1);
        return word;
    }

    /** Builds a term-frequency vector (word -> count) from tokens. */
    public Map<String, Integer> buildVector(List<String> tokens) {
        Map<String, Integer> vector = new HashMap<>();
        for (String token : tokens) {
            vector.merge(token, 1, Integer::sum);
        }
        return vector;
    }

    /** Computes cosine similarity between two term-frequency vectors. */
    public double cosineSimilarity(Map<String, Integer> v1, Map<String, Integer> v2) {
        Set<String> allWords = new HashSet<>();
        allWords.addAll(v1.keySet());
        allWords.addAll(v2.keySet());

        double dotProduct = 0, mag1 = 0, mag2 = 0;
        for (String word : allWords) {
            int a = v1.getOrDefault(word, 0);
            int b = v2.getOrDefault(word, 0);
            dotProduct += a * b;
            mag1 += a * a;
            mag2 += b * b;
        }
        if (mag1 == 0 || mag2 == 0) return 0.0;
        return dotProduct / (Math.sqrt(mag1) * Math.sqrt(mag2));
    }

    /** Levenshtein edit distance — used for typo-tolerant keyword matching. */
    public int levenshtein(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                dp[i][j] = Math.min(Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + cost);
            }
        }
        return dp[a.length()][b.length()];
    }
}
