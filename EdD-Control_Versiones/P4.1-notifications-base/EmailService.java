public class EmailService implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        // Paso 7: Log
        System.out.println("LOG: Preparando envío de notificación de tipo Email...");
 
        // Paso 8: Validación
        if (message == null || message.isEmpty()) {
            System.out.println("LOG ERROR: Mensaje de email vacío o nulo.");
            return;
        }
        // Información de envío
        System.out.println("Enviando email a " + recipient + ": " + message);
    }
}