package factory;

import notification.Notification;
import notifications.EmailNotification;
import notifications.SMSNotification;
import notifications.WhatsAppNotification;

public class NotificationFactory {
    
    public static Notification createNotification(String type) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Notification type cannot be null or empty");
        }
        
        switch (type.toUpperCase()) {
            case "EMAIL":
                System.out.println("🏭 Factory: Creating Email notification...");
                return new EmailNotification();
                
            case "SMS":
                System.out.println("🏭 Factory: Creating SMS notification...");
                return new SMSNotification();
                
            case "WHATSAPP":
                System.out.println("🏭 Factory: Creating WhatsApp notification...");
                return new WhatsAppNotification();
                
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}