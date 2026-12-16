import java.util.Scanner;

abstract class Notification {
    protected String recipient;
    protected String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    Notification(Notification other) {
        this(other.recipient, other.message);
    }

    abstract void send();
}

class EmailNotification extends Notification {
    private String subject;
    private boolean attachment;

    EmailNotification(String recipient, String message, String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification other) {
        super(other);
        this.subject = other.subject;
        this.attachment = other.attachment;
    }

    @Override
    void send() {
        System.out.println("EMAIL to " + recipient + " | Subject: " + subject +
                " | Attachment: " + attachment + " | " + message);
    }
}

class SMSNotification extends Notification {
    private String phoneNumber;
    private int characterLimit;

    SMSNotification(String recipient, String message, String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification other) {
        super(other);
        this.phoneNumber = other.phoneNumber;
        this.characterLimit = other.characterLimit;
    }

    @Override
    void send() {
        String outgoing = message.length() > characterLimit
                ? message.substring(0, characterLimit) : message;
        System.out.println("SMS to " + phoneNumber + " (" + recipient + "): " + outgoing);
    }
}

class PushNotification extends Notification {
    private String deviceId;
    private String priority;

    PushNotification(String recipient, String message, String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification other) {
        super(other);
        this.deviceId = other.deviceId;
        this.priority = other.priority;
    }

    @Override
    void send() {
        System.out.println("PUSH to device " + deviceId + " | Priority: " +
                priority + " | " + recipient + ": " + message);
    }
}

public class Q9NotificationService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter recipient and message (use _ instead of spaces): ");
        String recipient = sc.next();
        String message = sc.next().replace('_', ' ');

        System.out.print("Enter email subject (use _ instead of spaces) and attachment true/false: ");
        EmailNotification email = new EmailNotification(recipient, message,
                sc.next().replace('_', ' '), sc.nextBoolean());

        System.out.print("Enter phone number and SMS character limit: ");
        SMSNotification sms = new SMSNotification(recipient, message, sc.next(), sc.nextInt());

        System.out.print("Enter device ID and push priority: ");
        PushNotification push = new PushNotification(recipient, message, sc.next(), sc.next());

        System.out.println("\\nSending through all channels:");
        email.send();
        sms.send();
        push.send();

        // Copy constructors preserve each channel's own fields as well as base fields.
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        System.out.println("\\nResending copies:");
        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
        sc.close();
    }
}
