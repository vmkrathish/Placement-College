class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Copy constructor for base fields
    Notification(Notification other) {
        this.recipient = other.recipient;
        this.message = other.message;
    }

    void send() {
        System.out.println("Sending notification to " + recipient + ": " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean hasAttachment;

    EmailNotification(String recipient, String message, String subject, boolean hasAttachment) {
        super(recipient, message);
        this.subject = subject;
        this.hasAttachment = hasAttachment;
    }

    // Copy constructor preserving EmailNotification details
    EmailNotification(EmailNotification other) {
        super(other);
        this.subject = other.subject;
        this.hasAttachment = other.hasAttachment;
    }

    @Override
    void send() {
        System.out.println("[EMAIL] To: " + recipient
                + " | Subject: " + subject
                + " | Attachment: " + hasAttachment
                + " | Message: " + message);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message, String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = Math.max(0, characterLimit);
        this.message = truncate(this.message, this.characterLimit);
    }

    // Copy constructor preserving SMSNotification details and enforcing limit
    SMSNotification(SMSNotification other) {
        super(other);
        this.phoneNumber = other.phoneNumber;
        this.characterLimit = other.characterLimit;
        this.message = truncate(this.message, this.characterLimit);
    }

    private static String truncate(String text, int limit) {
        if (text == null || text.length() <= limit) {
            return text;
        }
        return text.substring(0, limit);
    }

    @Override
    void send() {
        System.out.println("[SMS] To: " + recipient + " (" + phoneNumber + ")"
                + " | Limit: " + characterLimit
                + " | Message: " + message);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message, String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor preserving PushNotification details
    PushNotification(PushNotification other) {
        super(other);
        this.deviceId = other.deviceId;
        this.priority = other.priority;
    }

    @Override
    void send() {
        System.out.println("[PUSH] To: " + recipient
                + " | Device: " + deviceId
                + " | Priority: " + priority
                + " | Message: " + message);
    }
}

public class NotificationServiceDemo {
    public static void main(String[] args) {
        String user = "Aarav";
        String body = "Your exam hall ticket and seating details are now available on the student portal.";

        // 1. Send the same message across all three channels
        EmailNotification email = new EmailNotification(
                user, body, "Exam Hall Ticket Released", true);
        SMSNotification sms = new SMSNotification(
                user, body, "+91-9876543210", 40);
        PushNotification push = new PushNotification(
                user, body, "DEV-ANDROID-8841", "HIGH");

        Notification[] channels = {email, sms, push};
        System.out.println("--- Initial Send Across All Channels ---");
        for (Notification n : channels) {
            n.send();
        }

        // 2. Resend copies over each channel, keeping channel-specific fields
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        System.out.println("\n--- Resent Copies ---");
        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}