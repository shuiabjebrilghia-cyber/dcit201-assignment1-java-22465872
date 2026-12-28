/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 4 - Abstraction Test
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new Sms(
            "0241234567",
            "Your MoMo transaction was successful. Thank you for using our service."
        );

        Notification email = new Email(
            "ama@example.com",
            "Welcome! Your account has been created successfully."
        );

        Notification push = new Push(
            "tok_123456789",
            "You have received a new notification."
        );

        Notification invalidEmail = new Email(
            "invalid-email",
            "This notification should fail."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidEmail);

        double totalCost = service.sendAll();

        System.out.printf(
            "%nTotal notification cost: GHS %.2f%n",
            totalCost
        );

        service.scheduleAll("2027-01-05 10:00");
    }
}