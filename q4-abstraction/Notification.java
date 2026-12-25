/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 4 (abstraction)
 */

public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed to send notification: invalid recipient " + recipient;
        }

        return "Sent via " + getChannel() + " to " + recipient + ": " + message;
    }

    public final String preview() {
        String preview = (message != null && message.length() > 30)
            ? message.substring(0, 30) + "..."
            : message;
        return String.format("[%s] To: %s | Message: %s | Cost: GHS %.2f",
            getChannel(), recipient, preview, getCost());
    }

}
