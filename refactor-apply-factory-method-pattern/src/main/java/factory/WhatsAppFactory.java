package factory;


public class WhatsAppFactory extends NotificationFactory {
    @Override
    protected Notification createNotification() {
        return new WhatsAppNotification();
    }
}
