
package factory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FactoryTest {

    @Test
    void shouldSendEmailNotification() {

        NotificationFactory factory = new EmailFactory();
        NotificationService service = new NotificationService(factory);

        service.notify("Hello Fernando!");

        assertInstanceOf(EmailNotification.class,
                factory.createNotification());
    }

    @Test
    void shouldSendSMSNotification() {

        NotificationFactory factory = new SMSFactory();
        NotificationService service = new NotificationService(factory);

        service.notify("Hello Fernando!");

        assertInstanceOf(SMSNotification.class,
                factory.createNotification());
    }

    @Test
    void shouldSendWhatsAppNotification() {

        NotificationFactory factory = new WhatsAppFactory();
        NotificationService service = new NotificationService(factory);

        service.notify("Hello Fernando!");

        assertInstanceOf(WhatsAppNotification.class,
                factory.createNotification());
    }

    @Test
    void shouldUseInjectedFactory() {

        NotificationFactory factory = mock(NotificationFactory.class);
        Notification notification = mock(Notification.class);

        when(factory.createNotification()).thenReturn(notification);

        NotificationService service = new NotificationService(factory);

        service.notify("Hello Fernando!");

        verify(factory, times(1)).sendNotification("Hello Fernando!");
    }
}
