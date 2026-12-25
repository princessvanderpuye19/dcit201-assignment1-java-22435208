/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 4 (abstraction)
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications;

    public NotificationService() {
        this.notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
