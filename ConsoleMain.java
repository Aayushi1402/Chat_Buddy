package chatbot;

import java.util.Scanner;

/**
 * Console-based entry point (fallback if GUI/display isn't available,
 * e.g. running on a server or via plain terminal).
 * Run: java chatbot.ConsoleMain
 */
public class ConsoleMain {
    public static void main(String[] args) {
        ChatEngine engine = new ChatEngine();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println(" ChatBuddy — Java AI Chatbot (Console)");
        System.out.println(" Type 'bye' or 'exit' to quit.");
        System.out.println("=========================================");
        System.out.print("ChatBuddy: Hello! Ask me about Java, NLP, ML, or just say hi!\n\n");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();
            String response = engine.getResponse(input);
            System.out.println("ChatBuddy: " + response + "\n");

            if (input.trim().equalsIgnoreCase("bye") || input.trim().equalsIgnoreCase("exit")) {
                break;
            }
        }
        scanner.close();
    }
}
