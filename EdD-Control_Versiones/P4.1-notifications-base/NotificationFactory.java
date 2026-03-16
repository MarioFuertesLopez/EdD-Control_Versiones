public class NotificationFactory {
    public static NotificationService getService(String type) {
        if (type == null) return null;
        
        if (type.equalsIgnoreCase("email")) {
            return new EmailService();
        } else if (type.equalsIgnoreCase("sms")) {
            return new SMSService();
        } else if (type.equalsIgnoreCase("push")) {
            return new PushService();
        }
        return null;
    }
}