
import javax.swing.*;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    JTextArea chatArea;
    JTextField inputField;
    Chatbot bot = new Chatbot();

    public ChatbotGUI() {

        setTitle("Smart AI Chatbot");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());

        inputField = new JTextField();
        JButton sendButton = new JButton("Send");

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        chatArea.setText("AI Bot: Hello! Welcome to Smart AI Chatbot.\n");

        setVisible(true);
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("\nYou: " + message + "\n");

        String response = bot.getResponse(message);

        chatArea.append("AI Bot: " + response + "\n");

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ChatbotGUI());
    }
}
