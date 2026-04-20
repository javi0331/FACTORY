package notifications;

import notification.Notification;

public class EmailNotification implements Notification {
    
    @Override
    public void send(String recipient, String message) {
        System.out.println("\n📧 [EMAIL NOTIFICATION]");
        System.out.println("─".repeat(60));
        System.out.println("To: " + recipient);
        System.out.println("Subject: Notification from System");
        System.out.println("Message: " + message);
        System.out.println("─".repeat(60));
        System.out.println("✓ Email sent successfully via SMTP server");
    }
    
    @Override
    public String getType() {
        return "EMAIL";
    }
}