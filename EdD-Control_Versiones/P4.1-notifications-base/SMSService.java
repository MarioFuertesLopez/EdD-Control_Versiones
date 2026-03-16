public class SMSService implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        // Paso 7: Log
        System.out.println("LOG: Preparando envío de notificación de tipo SMS...");
        // Paso 8: Validación
        if (message == null || message.isEmpty()) {
            System.out.println("LOG ERROR: Mensaje de SMS vacío o nulo.");
            return;
        }
        // Envío de información
        System.out.println("Enviando SMS a " + recipient + ": " + message);
    }
}