package notifications;

import notification.Notification;

public class SMSNotification implements Notification {
    
    @Override
    public void send(String recipient, String message) {
        System.out.println("\n📱 [SMS NOTIFICATION]");
        System.out.println("─".repeat(60));
        System.out.println("Phone: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Characters: " + message.length() + "/160");
        System.out.println("─".repeat(60));
        System.out.println("✓ SMS sent successfully via Twilio gateway");
    }
    
    @Override
    public String getType() {
        return "SMS";
    }
}