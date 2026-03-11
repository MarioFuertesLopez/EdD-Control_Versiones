// NotificationManager.java - Código refactorizado
public class NotificationManager {
    
    // Instanciamos los servicios (esto es necesario para usarlos dentro de los if)
    private NotificationService emailService = new EmailService();
    private NotificationService smsService = new SMSService();
    private NotificationService pushService = new PushService();
    
    public void send(String type, String message, String recipient) {
        if (type.equals("email")) {
            // Ahora delegamos en la clase especializada
            emailService.send(message, recipient);
        } else if (type.equals("sms")) {
            // Ahora delegamos en la clase especializada
            smsService.send(message, recipient);
        } else if (type.equals("push")) {
            // Ahora delegamos en la clase especializada
            pushService.send(message, recipient);
        }
    }
}