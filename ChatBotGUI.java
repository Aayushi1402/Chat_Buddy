package chatbot;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Java Swing GUI for the chatbot — dark themed chat window
 * for real-time interactive communication.
 */
public class ChatBotGUI extends JFrame {

    private final ChatEngine engine = new ChatEngine();
    private JTextPane chatPane;
    private JTextField inputField;
    private StyledDocument doc;

    // Dark theme palette
    private static final Color BG_DARK = new Color(18, 18, 22);
    private static final Color PANEL_DARK = new Color(28, 28, 34);
    private static final Color ACCENT = new Color(0, 200, 150);
    private static final Color USER_COLOR = new Color(120, 180, 255);
    private static final Color BOT_COLOR = new Color(0, 220, 170);
    private static final Color TEXT_MUTED = new Color(150, 150, 160);

    public ChatBotGUI() {
        setTitle("ChatBuddy — Java AI Chatbot");
        setSize(520, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_DARK);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildChatArea(), BorderLayout.CENTER);
        add(buildInputArea(), BorderLayout.SOUTH);

        printBotMessage("Hello! I'm ChatBuddy 🤖. Ask me about Java, NLP, ML, or just say hi!");
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setBackground(PANEL_DARK);
        header.setPreferredSize(new Dimension(getWidth(), 60));
        JLabel title = new JLabel("💬 ChatBuddy — AI Chatbot");
        title.setForeground(ACCENT);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(title);
        return header;
    }

    private JScrollPane buildChatArea() {
        chatPane = new JTextPane();
        chatPane.setEditable(false);
        chatPane.setBackground(BG_DARK);
        chatPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        doc = chatPane.getStyledDocument();

        JScrollPane scrollPane = new JScrollPane(chatPane);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    private JPanel buildInputArea() {
        JPanel inputPanel = new JPanel(new BorderLayout(8, 0));
        inputPanel.setBackground(PANEL_DARK);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();
        inputField.setBackground(new Color(40, 40, 48));
        inputField.setForeground(Color.WHITE);
        inputField.setCaretColor(Color.WHITE);
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        inputField.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        inputField.addActionListener(this::handleSend);

        JButton sendButton = new JButton("Send");
        sendButton.setBackground(ACCENT);
        sendButton.setForeground(Color.BLACK);
        sendButton.setFocusPainted(false);
        sendButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        sendButton.addActionListener(this::handleSend);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        return inputPanel;
    }

    private void handleSend(ActionEvent e) {
        String userText = inputField.getText().trim();
        if (userText.isEmpty()) return;

        printUserMessage(userText);
        inputField.setText("");

        // Simulate slight "thinking" delay for realism, off the EDT block
        Timer timer = new Timer(300, evt -> {
            String response = engine.getResponse(userText);
            printBotMessage(response);
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void printUserMessage(String message) {
        appendStyledText("You", message, USER_COLOR, StyleConstants.ALIGN_RIGHT);
    }

    private void printBotMessage(String message) {
        appendStyledText("ChatBuddy", message, BOT_COLOR, StyleConstants.ALIGN_LEFT);
    }

    private void appendStyledText(String sender, String message, Color color, int alignment) {
        try {
            SimpleAttributeSet paraAttrs = new SimpleAttributeSet();
            StyleConstants.setAlignment(paraAttrs, alignment);

            SimpleAttributeSet nameAttrs = new SimpleAttributeSet();
            StyleConstants.setForeground(nameAttrs, color);
            StyleConstants.setBold(nameAttrs, true);
            StyleConstants.setFontSize(nameAttrs, 12);

            SimpleAttributeSet msgAttrs = new SimpleAttributeSet();
            StyleConstants.setForeground(msgAttrs, Color.WHITE);
            StyleConstants.setFontSize(msgAttrs, 14);

            SimpleAttributeSet timeAttrs = new SimpleAttributeSet();
            StyleConstants.setForeground(timeAttrs, TEXT_MUTED);
            StyleConstants.setFontSize(timeAttrs, 10);

            String time = new SimpleDateFormat("HH:mm").format(new Date());

            int start = doc.getLength();
            doc.insertString(doc.getLength(), sender + "  ", nameAttrs);
            doc.insertString(doc.getLength(), time + "\n", timeAttrs);
            doc.insertString(doc.getLength(), message + "\n\n", msgAttrs);
            doc.setParagraphAttributes(start, doc.getLength() - start, paraAttrs, false);

            chatPane.setCaretPosition(doc.getLength());
        } catch (BadLocationException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatBotGUI().setVisible(true));
    }
}
