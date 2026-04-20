import factory.NotificationFactory;
import notification.Notification;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║        FACTORY PATTERN - NOTIFICATION SYSTEM              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // SCENARIO 1: Email Notification
        System.out.println("═".repeat(60));
        System.out.println("SCENARIO 1: Sending Email Notification");
        System.out.println("═".repeat(60));
        
        Notification emailNotification = NotificationFactory.createNotification("EMAIL");
        emailNotification.send(
            "usuario@example.com",
            "Your order #12345 has been shipped and will arrive in 2-3 business days."
        );
        
        pause(1000);
        
        // SCENARIO 2: SMS Notification
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("SCENARIO 2: Sending SMS Notification");
        System.out.println("═".repeat(60));
        
        Notification smsNotification = NotificationFactory.createNotification("SMS");
        smsNotification.send(
            "+57 300 123 4567",
            "Your verification code is: 847592. Valid for 5 minutes."
        );
        
        pause(1000);
        
        // SCENARIO 3: WhatsApp Notification
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("SCENARIO 3: Sending WhatsApp Notification");
        System.out.println("═".repeat(60));
        
        Notification whatsappNotification = NotificationFactory.createNotification("WHATSAPP");
        whatsappNotification.send(
            "+57 301 987 6543",
            "¡Hola! Tu cita médica está confirmada para mañana a las 10:00 AM."
        );
        
        pause(1000);
        
        // SCENARIO 4: Multiple Notifications (Broadcast)
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("SCENARIO 4: Broadcasting to All Channels");
        System.out.println("═".repeat(60));
        
        String broadcastMessage = "URGENT: System maintenance scheduled for tonight at 11 PM.";
        String[] channels = {"EMAIL", "SMS", "WHATSAPP"};
        
        for (String channel : channels) {
            Notification notification = NotificationFactory.createNotification(channel);
            
            if (channel.equals("EMAIL")) {
                notification.send("admin@company.com", broadcastMessage);
            } else if (channel.equals("SMS")) {
                notification.send("+57 300 111 2222", broadcastMessage);
            } else {
                notification.send("+57 301 333 4444", broadcastMessage);
            }
            
            pause(500);
        }
        
        // SCENARIO 5: Error Handling
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("SCENARIO 5: Testing Error Handling");
        System.out.println("═".repeat(60));
        
        try {
            System.out.println("\nAttempting to create invalid notification type...");
            Notification invalid = NotificationFactory.createNotification("TELEGRAM");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
            System.out.println("✓ Error handled correctly");
        }
        
        // Summary
        System.out.println("\n\n" + "═".repeat(60));
        System.out.println("NOTIFICATION SYSTEM SUMMARY");
        System.out.println("═".repeat(60));
        System.out.println("✓ Email notifications: SMTP protocol");
        System.out.println("✓ SMS notifications: Twilio gateway");
        System.out.println("✓ WhatsApp notifications: Business API");
        System.out.println("✓ Factory pattern: Centralized object creation");
        System.out.println("═".repeat(60));
        
        System.out.println("\n" + "═".repeat(60));
        System.out.println("SIMULATION COMPLETE - Factory pattern simplifies object creation!");
        System.out.println("═".repeat(60));
    }
    
    private static void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}