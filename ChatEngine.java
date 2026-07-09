package chatbot;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Core chatbot engine.
 * Pipeline:
 *  1. Fast rule-based regex match (greetings, thanks, bye, etc.)
 *  2. NLP + ML-style cosine-similarity match against FAQ knowledge base
 *  3. Fallback response + logs unknown question for future training
 */
public class ChatEngine {

    private final KnowledgeBase kb;
    private final NLPProcessor nlp;
    private static final double SIMILARITY_THRESHOLD = 0.35;
    private static final String UNKNOWN_LOG_FILE = "unknown_questions.txt";

    public ChatEngine() {
        this.kb = new KnowledgeBase();
        this.nlp = new NLPProcessor();
    }

    public String getResponse(String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return "Please type something so I can help you!";
        }

        String input = userInput.trim();

        // Step 1: Rule-based quick match
        for (Map.Entry<String, String> rule : kb.getRulePatterns().entrySet()) {
            if (Pattern.compile(rule.getKey(), Pattern.CASE_INSENSITIVE).matcher(input).find()) {
                return rule.getValue();
            }
        }

        // Step 2: NLP/ML similarity match against FAQ bank
        List<String> inputTokens = nlp.tokenize(input);
        Map<String, Integer> inputVector = nlp.buildVector(inputTokens);

        String bestAnswer = null;
        double bestScore = 0.0;

        for (KnowledgeBase.FAQ faq : kb.getFaqs()) {
            Map<String, Integer> faqVector = nlp.buildVector(nlp.tokenize(faq.question));
            double score = nlp.cosineSimilarity(inputVector, faqVector);
            if (score > bestScore) {
                bestScore = score;
                bestAnswer = faq.answer;
            }
        }

        if (bestScore >= SIMILARITY_THRESHOLD) {
            return bestAnswer;
        }

        // Step 3: Fallback + log for retraining
        logUnknownQuestion(input);
        return "I'm not trained on that yet 🤔. I've noted your question so I can learn it later. Try rephrasing, or ask about Java, NLP, ML, or programming basics!";
    }

    private void logUnknownQuestion(String question) {
        try (FileWriter fw = new FileWriter(UNKNOWN_LOG_FILE, true)) {
            fw.write(question + System.lineSeparator());
        } catch (IOException e) {
            // Non-critical: fail silently so chat isn't interrupted
        }
    }
}
