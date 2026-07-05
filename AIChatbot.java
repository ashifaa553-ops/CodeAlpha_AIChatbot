import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AIChatbot {

    static HashMap<String, String> responses = new HashMap<>();
    static JTextPane chatArea;
    static JTextField inputField;

    public static void main(String[] args) {
        loadResponses();

        JFrame frame = new JFrame("AI Chatbot - CodeAlpha");
        frame.setSize(600, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("AI Chatbot", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBackground(new Color(33, 97, 140));
        title.setOpaque(true);
        title.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        frame.add(title, BorderLayout.NORTH);

        chatArea = new JTextPane();
        chatArea.setEditable(false);
        chatArea.setBackground(new Color(245, 245, 245));
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        inputPanel.setBackground(new Color(236, 240, 241));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(33, 97, 140), 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));

        JButton sendBtn = new JButton("Send ➤");
        sendBtn.setBackground(new Color(33, 97, 140));
        sendBtn.setForeground(Color.WHITE);
        sendBtn.setFont(new Font("Arial", Font.BOLD, 13));
        sendBtn.setFocusPainted(false);
        sendBtn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendBtn, BorderLayout.EAST);
        frame.add(inputPanel, BorderLayout.SOUTH);

        appendMessage("Bot",
                "Hello! I am your AI Assistant. How can I help you today?\nType 'help' to see what I can do! 😊",
                new Color(33, 97, 140));

        ActionListener sendAction = e -> {
            String userInput = inputField.getText().trim();
            if (!userInput.isEmpty()) {
                appendMessage("You", userInput, new Color(39, 174, 96));
                String response = getResponse(userInput.toLowerCase());
                appendMessage("Bot", response, new Color(33, 97, 140));
                inputField.setText("");
            }
        };

        sendBtn.addActionListener(sendAction);
        inputField.addActionListener(sendAction);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        inputField.requestFocus();
    }

    static void loadResponses() {
        responses.put("hello", "Hello! How are you doing today? 😊");
        responses.put("hi", "Hi there! How can I assist you? 😊");
        responses.put("hey", "Hey! What can I do for you today?");
        responses.put("good morning", "Good Morning! Have a wonderful day! ☀️");
        responses.put("good evening", "Good Evening! Hope your day went well! 🌙");
        responses.put("good night", "Good Night! Sweet dreams! 🌙");
        responses.put("bye", "Goodbye! Have a great day! 👋");
        responses.put("goodbye", "Goodbye! See you soon! 👋");
        responses.put("thank you", "You're welcome! 😊");
        responses.put("thanks", "You're welcome! Happy to help! 😊");

        responses.put("what is your name",
                "I am AI Chatbot, created as part of CodeAlpha Java Internship! 🤖");
        responses.put("who are you", "I am an AI Chatbot built using Java Swing! 🤖");
        responses.put("who created you",
                "I was created by a CodeAlpha Java Intern using Java programming! 💻");
        responses.put("what can you do",
                "I can answer questions about Java, OOP, programming concepts and more!");

        responses.put("help",
                "I can help you with:\n✅ Java basics\n✅ OOP concepts\n✅ Data structures\n✅ General questions\n✅ Greetings");

        responses.put("what is java",
                "Java is a high-level, object-oriented programming language. ☕");

        responses.put("what is oop",
                "OOP stands for Object-Oriented Programming.\n1. Encapsulation\n2. Inheritance\n3. Polymorphism\n4. Abstraction");

        responses.put("what is encapsulation",
                "Encapsulation is wrapping data and methods together in a class.");

        responses.put("what is inheritance",
                "Inheritance allows one class to inherit properties from another class.");

        responses.put("what is polymorphism",
                "Polymorphism means one thing in many forms.");

        responses.put("what is abstraction",
                "Abstraction hides implementation details and shows only functionality.");

        responses.put("what is array",
                "An array is a collection of similar data types stored together.");

        responses.put("what is arraylist",
                "ArrayList is a resizable array in Java.");

        responses.put("what is string",
                "String is a sequence of characters in Java.");

        responses.put("what is constructor",
                "Constructor is a special method called when object is created.");

        responses.put("what is interface",
                "Interface is a blueprint of a class containing abstract methods.");

        responses.put("what is exception",
                "Exception is an error during program execution handled by try-catch.");

        responses.put("what is codealpha",
                "CodeAlpha offers internship programs for students.");

        responses.put("what is internship",
                "Internship is practical work experience for students.");
    }

    static String getResponse(String input) {

        input = input.toLowerCase().trim();

        for (String key : responses.keySet()) {
            if (input.contains(key)) {
                return responses.get(key);
            }
        }

        if (input.contains("java"))
            return responses.get("what is java");

        if (input.contains("oop") || input.contains("object oriented"))
            return responses.get("what is oop");

        if (input.contains("encapsulation"))
            return responses.get("what is encapsulation");

        if (input.contains("inheritance"))
            return responses.get("what is inheritance");

        if (input.contains("polymorphism"))
            return responses.get("what is polymorphism");

        if (input.contains("abstraction"))
            return responses.get("what is abstraction");

        if (input.contains("array"))
            return responses.get("what is array");

        if (input.contains("arraylist"))
            return responses.get("what is arraylist");

        if (input.contains("string"))
            return responses.get("what is string");

        if (input.contains("constructor"))
            return responses.get("what is constructor");

        if (input.contains("interface"))
            return responses.get("what is interface");

        if (input.contains("exception"))
            return responses.get("what is exception");

        if (input.contains("help"))
            return responses.get("help");

        if (input.contains("hi") || input.contains("hello") || input.contains("hey"))
            return responses.get("hello");

        if (input.contains("bye") || input.contains("goodbye"))
            return responses.get("bye");

        if (input.contains("thank"))
            return responses.get("thanks");

        if (input.contains("name"))
            return responses.get("what is your name");

        if (input.contains("who"))
            return responses.get("who are you");

        if (input.contains("internship"))
            return responses.get("what is internship");

        if (input.contains("codealpha"))
            return responses.get("what is codealpha");

        return "I'm sorry, I didn't understand that. Type 'help'! 🤔";
    }

    static void appendMessage(String sender, String message, Color color) {
        StyledDocument doc = chatArea.getStyledDocument();
        Style style = chatArea.addStyle("Style", null);

        try {
            StyleConstants.setBold(style, true);
            StyleConstants.setForeground(style, color);
            doc.insertString(doc.getLength(), sender + ": ", style);

            StyleConstants.setBold(style, false);
            StyleConstants.setForeground(style, Color.DARK_GRAY);
            doc.insertString(doc.getLength(), message + "\n\n", style);

            chatArea.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }
}