/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 4 (abstraction)
 */

public class SmsNotification extends Notification implements Schedulable {
    private final String recipient;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
        this.recipient = recipient;
    }

    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return recipient != null && recipient.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        String msg = getMessage();
        int segments = (msg == null || msg.isEmpty()) ? 1 : (int) Math.ceil(msg.length() / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return String.format("[%s] Schedule failed: Invalid recipient (%s)", getChannel(), recipient);
        }
        return String.format("[%s] Scheduled for %s -> To: %s", getChannel(), dateTime, recipient);
    }
}



