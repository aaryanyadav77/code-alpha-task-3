
public class NLPProcessor {

    public String process(String input) {

        input = input.toLowerCase().trim();

        input = input.replaceAll("[^a-z0-9\\s]", "");

        return input;
    }
}
