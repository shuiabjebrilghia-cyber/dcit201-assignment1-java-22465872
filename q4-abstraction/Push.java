/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 4 - Abstraction
 */

public class Push extends Notification {

    public Push(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}