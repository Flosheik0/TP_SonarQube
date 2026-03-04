package ticketing;

/**
 * Entry point used to demonstrate the ticket purchase flow.
 */
public class Main {
    /**
     * Application entry point.
     *
     * @param args CLI arguments
     */
    public static void main(String[] args) {
    Event event = new Event(EventType.CONCERT, 100, 50);

        TicketService service = new TicketService();

        double total = service.buyTicket(
                event,
                2,
                false,
                false,
                true,
                false,
                false,
                false,
                "SUMMER",
                "user@mail.com"
        );

        System.out.println("TOTAL = " + total);
    }
}
