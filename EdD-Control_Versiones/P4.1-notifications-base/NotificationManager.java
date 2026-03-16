public class NotificationManager {
    
    // Servicios privados
    private NotificationService emailService = new EmailService();
    private NotificationService smsService = new SMSService();
    private NotificationService pushService = new PushService();
    
    public void send(String type, String message, String recipient) {
        if (type.equals("email")) {
            // Clase email
            emailService.send(message, recipient);
        } else if (type.equals("sms")) {
            // Clase sms
            smsService.send(message, recipient);
        } else if (type.equals("push")) {
            // Clase push
            pushService.send(message, recipient);
        }
    }
}
// Cambio para forzar conflicto 