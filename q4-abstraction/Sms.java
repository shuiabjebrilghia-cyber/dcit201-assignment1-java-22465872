/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 4 - Abstraction
 */

public class Sms extends Notification implements Schedulable {

    public Sms(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        return Math.ceil(messageLength / 160.0) * 0.05;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for " + dateTime);
    }
}