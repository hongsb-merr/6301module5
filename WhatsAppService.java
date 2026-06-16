/**
 * A class that represents a WhatsApp notification system.
 * Implements the NotificationMedium interface.
 * The SMSService class was provided to ChatGPT and was prompted to create the new class below.
 * It was determined that the output given was appropriate for maintenance integrity after reviewing.
 * Documentation was added afterward.
 * @author Seol Hong
 * @version 1.0.0
 */
public class WhatsAppService implements NotificationMedium {
    /**
     * Method to send a WhatsApp notification.
     * @param message The message to be sent
     */
    public void send(String message) {
        System.out.println("[WhatsApp] Sending message: " + message);
    }
}

