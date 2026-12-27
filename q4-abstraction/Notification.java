// Name: Keith Annang Gogoh
// Student ID: 22471355
// Question 4: Abstraction

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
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
            return getChannel() + " failed: Invalid recipient "
                    + recipient;
        }

        String preview = message;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return String.format(
                "%s | To: %s | Message: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}