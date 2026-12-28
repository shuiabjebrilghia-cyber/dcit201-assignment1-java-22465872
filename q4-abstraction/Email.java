/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 4 - Abstraction
 */

public class Email extends Notification implements Schedulable {

    public Email(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        String recipient = getRecipient();

        if (recipient == null) {
            return false;
        }

        int atPosition = recipient.indexOf('@');
        int dotPosition = recipient.lastIndexOf('.');

        return atPosition > 0
                && dotPosition > atPosition + 1
                && dotPosition < recipient.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("Email scheduled for " + dateTime);
    }
}