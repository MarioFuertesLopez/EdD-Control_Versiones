public class PushService implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        // Paso 7: Log
        System.out.println("LOG: Preparando envío de notificación de tipo Push...");
        // Paso 8: Validación
        if (message == null || message.isEmpty()) {
            System.out.println("LOG ERROR: Mensaje de notificación push vacío o nulo.");
            return;
        }
        // Información de envío
        System.out.println("Enviando push a " + recipient + ": " + message);
    }
}