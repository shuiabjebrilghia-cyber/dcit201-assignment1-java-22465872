/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 4 - Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {

        double totalCost = 0;

        System.out.println("SENDING NOTIFICATIONS");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        System.out.println("\nSCHEDULING NOTIFICATIONS");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                schedulable.schedule(dateTime);
            }
        }
    }
}