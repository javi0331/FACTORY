package notifications;

import notification.Notification;

public class WhatsAppNotification implements Notification {
    
    @Override
    public void send(String recipient, String message) {
        System.out.println("\n💬 [WHATSAPP NOTIFICATION]");
        System.out.println("─".repeat(60));
        System.out.println("WhatsApp: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Status: Delivered ✓✓");
        System.out.println("─".repeat(60));
        System.out.println("✓ WhatsApp message sent via Business API");
    }
    
    @Override
    public String getType() {
        return "WHATSAPP";
    }
}