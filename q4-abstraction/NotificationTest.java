/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 4 (abstraction)
 */

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Meeting postponed till further notice."));


        String longMessage = "Reminder: The project presentation starts promptly at 8:00 AM tomorrow in the CEO'S office. Please bring your work ID card and ensure your files are ready and up to date.";
        service.add(new SmsNotification("0559876543", longMessage));

        
        service.add(new EmailNotification("vandy29@gmail.com", "Your meal purchase from Bolt was succeful."));

    
        service.add(new PushNotification("tok_device987654321", "Your library book is due tomorrow!"));

    
        service.add(new SmsNotification("241234567", "Your contact is incorrect."));

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();

        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2021-12-26 05:00");
    
        
    }
    
    
}
