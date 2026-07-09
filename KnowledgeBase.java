package chatbot;

import java.util.*;

/**
 * Stores the chatbot's "training data":
 *  - FAQ pairs used for ML-style similarity matching
 *  - Quick rule-based regex patterns for greetings/small talk
 */
public class KnowledgeBase {

    public static class FAQ {
        String question;
        String answer;
        FAQ(String q, String a) { this.question = q; this.answer = a; }
    }

    private final List<FAQ> faqs = new ArrayList<>();
    private final Map<String, String> rulePatterns = new LinkedHashMap<>();

    public KnowledgeBase() {
        loadRules();
        loadFAQs();
    }

    // Quick regex-based rules checked first (fast path for small talk)
    private void loadRules() {
        rulePatterns.put("\\b(hi|hello|hey|good morning|good evening)\\b",
                "Hello! 👋 I'm ChatBuddy, your assistant. Ask me anything!");
        rulePatterns.put("\\b(bye|goodbye|see you|exit|quit)\\b",
                "Goodbye! Have a great day ahead. 😊");
        rulePatterns.put("\\b(thank you|thanks|thank u)\\b",
                "You're welcome! Happy to help.");
        rulePatterns.put("\\b(your name|who are you)\\b",
                "I'm ChatBuddy — a Java-based AI chatbot built with NLP + rule-based logic.");
        rulePatterns.put("\\b(how are you)\\b",
                "I'm just code, but I'm running smoothly! How can I help you today?");
    }

    // FAQ training data used for cosine-similarity matching
    private void loadFAQs() {
        faqs.add(new FAQ("What is Java", "Java is a high-level, object-oriented programming language known for portability (write once, run anywhere)."));
        faqs.add(new FAQ("What is a chatbot", "A chatbot is a software application that simulates human conversation using rules or AI/NLP techniques."));
        faqs.add(new FAQ("What is NLP", "NLP (Natural Language Processing) is a field of AI that helps computers understand and process human language."));
        faqs.add(new FAQ("What is machine learning", "Machine Learning is a subset of AI where systems learn patterns from data instead of following explicit hard-coded rules."));
        faqs.add(new FAQ("What is Spring Boot", "Spring Boot is a Java framework used to build stand-alone, production-ready backend applications quickly."));
        faqs.add(new FAQ("What is React", "React is a JavaScript library used to build fast and interactive user interfaces, mainly for single-page applications."));
        faqs.add(new FAQ("What can you do", "I can answer FAQs, chat casually, and respond using NLP-based similarity matching. Try asking about Java, NLP, or ML!"));
        faqs.add(new FAQ("How do I learn programming", "Start with the basics of a language like Java or Python, build small projects, and gradually move to bigger ones."));
        faqs.add(new FAQ("What is data structure", "A data structure is a way of organizing and storing data so it can be accessed and modified efficiently, e.g. trees, graphs, arrays."));
        faqs.add(new FAQ("What is an algorithm", "An algorithm is a step-by-step procedure or set of rules for solving a problem or performing a computation."));
        faqs.add(new FAQ("What is object oriented programming", "OOP is a programming paradigm based on objects containing data and methods, using concepts like inheritance, encapsulation, and polymorphism."));
        faqs.add(new FAQ("What time is it", "I don't have access to real-time system clock in this demo, but you can check your device's clock!"));
        faqs.add(new FAQ("Tell me a joke", "Why do programmers prefer dark mode? Because light attracts bugs! 😄"));
        faqs.add(new FAQ("Who created you", "I was built in Java as part of an AI Chatbot mini-project — created and trained with custom FAQ data."));
        faqs.add(new FAQ("What is GUI", "GUI stands for Graphical User Interface — a visual way for users to interact with software using windows, buttons, and menus."));
    }

    public List<FAQ> getFaqs() {
        return faqs;
    }

    public Map<String, String> getRulePatterns() {
        return rulePatterns;
    }
}
