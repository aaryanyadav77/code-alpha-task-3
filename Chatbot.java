
import java.time.LocalDate;
import java.time.LocalTime;

public class Chatbot {

    NLPProcessor nlp = new NLPProcessor();

    public String getResponse(String message) {

        String input = nlp.process(message);

        if (input.contains("hello") ||
                input.contains("hi")) {
            return "Hello! How can I help you?";
        }

        else if (input.contains("your name")) {
            return "I am Smart AI Chatbot.";
        }

        else if (input.contains("how are you")) {
            return "I am fine! How can I help you?";
        }

        else if (input.contains("java")) {
            return "Java is an object-oriented programming language.";
        }

        else if (input.contains("python")) {
            return "Python is a popular programming language.";
        }

        else if (input.contains("what is ai")) {
            return "AI means Artificial Intelligence.";
        }

        else if (input.contains("date")) {
            return "Today's date: " + LocalDate.now();
        }

        else if (input.contains("time")) {
            return "Current time: " + LocalTime.now()
                    .withNano(0);
        }

        else if (input.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        else {
            return "Sorry, I don't understand. Please ask another question.";
        }
    }
}
