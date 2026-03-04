package ticketing;

/**
 * Sends email notifications for ticket purchases.
 */
public class EmailService {
    /**
     * Sends a confirmation email.
     *
     * @param email recipient email address
     */
    public void send(String email) {
        System.out.println("Email sent to " + email);
    }
}
