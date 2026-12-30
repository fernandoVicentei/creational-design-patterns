package factory;

public class Main {

    public static void main(String[] args) {

        NotificationFactory factory = new EmailFactory();

        NotificationService service = new NotificationService(factory);

        service.notify("Hello Fernando!");
    }
}